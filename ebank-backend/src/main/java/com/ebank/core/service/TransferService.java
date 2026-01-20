package com.ebank.core.service;

import com.ebank.core.dto.TransferRequest;
import com.ebank.core.dto.TransferResponse;
import com.ebank.core.entity.*;
import com.ebank.core.repository.AccountRepository;
import com.ebank.core.repository.ClientRepository;
import com.ebank.core.repository.OperationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransferService {

    private final ClientRepository clientRepo;
    private final AccountRepository accountRepo;
    private final OperationRepository operationRepo;

    @Transactional
    public TransferResponse transfer(String clientLogin, TransferRequest req) {

        Client client = clientRepo.findByUserLogin(clientLogin)
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable"));

        // compte source doit appartenir au client
        Account source = accountRepo.findByIdAndClientId(req.getSourceAccountId(), client.getId())
                .orElseThrow(() -> new IllegalArgumentException("Compte source introuvable"));

        Account dest = accountRepo.findByRib(req.getDestinationRib())
                .orElseThrow(() -> new IllegalArgumentException("Compte destinataire introuvable"));

        if (source.getId().equals(dest.getId())) {
            throw new IllegalArgumentException("Virement impossible vers le même compte");
        }

        // RG_11 : compte source pas bloqué / clôturé
        if (source.getStatus() == AccountStatus.BLOQUE || source.getStatus() == AccountStatus.CLOTURE) {
            throw new IllegalArgumentException("Compte bloqué ou clôturé");
        } // :contentReference[oaicite:1]{index=1}

        // (Option sécurité métier, pas explicitement demandé mais logique)
        if (dest.getStatus() == AccountStatus.CLOTURE) {
            throw new IllegalArgumentException("Compte destinataire clôturé");
        }

        BigDecimal amount = req.getAmount();

        // RG_12 : solde > montant (strictement supérieur)
        if (source.getBalance().compareTo(amount) <= 0) {
            throw new IllegalArgumentException("Solde insuffisant");
        } // :contentReference[oaicite:2]{index=2}

        // RG_13 : débit source
        source.setBalance(source.getBalance().subtract(amount)); // :contentReference[oaicite:3]{index=3}

        // RG_14 : crédit destinataire
        dest.setBalance(dest.getBalance().add(amount)); // :contentReference[oaicite:4]{index=4}

        // Persist balances
        accountRepo.save(source);
        accountRepo.save(dest);

        // RG_15 : tracer 2 opérations + dates précises
        LocalDateTime now = LocalDateTime.now();

        operationRepo.save(Operation.builder()
                .account(source)
                .type(OperationType.DEBIT)
                .amount(amount)
                .operationDate(now)
                .label("Virement vers " + dest.getRib() + " - " + req.getMotif())
                .build());

        operationRepo.save(Operation.builder()
                .account(dest)
                .type(OperationType.CREDIT)
                .amount(amount)
                .operationDate(now)
                .label("Virement en votre faveur de " + source.getRib() + " - " + req.getMotif())
                .build()); // :contentReference[oaicite:5]{index=5}

        return new TransferResponse(
                source.getRib(),
                dest.getRib(),
                amount,
                req.getMotif(),
                now,
                source.getBalance(),
                dest.getBalance()
        );
    }
}
