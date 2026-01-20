package com.ebank.core.service;

import com.ebank.core.dto.AccountCreateRequest;
import com.ebank.core.dto.AccountResponse;
import com.ebank.core.entity.*;
import com.ebank.core.repository.AccountRepository;
import com.ebank.core.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepo;
    private final ClientRepository clientRepo;

    public AccountResponse createAccount(AccountCreateRequest req) {


        Client client = clientRepo.findByIdentityNumber(req.getIdentityNumber())
                .orElseThrow(() -> new IllegalArgumentException("Identité introuvable"));


        if (!isValidRib(req.getRib())) {
            throw new IllegalArgumentException("RIB invalide");
        }

        if (accountRepo.existsByRib(req.getRib())) {
            throw new IllegalArgumentException("RIB déjà utilisé");
        }


        Account account = Account.builder()
                .rib(req.getRib())
                .status(AccountStatus.OUVERT)
                .balance(BigDecimal.ZERO)
                .client(client)
                .build();

        Account saved = accountRepo.save(account);

        return new AccountResponse(
                saved.getId(),
                saved.getRib(),
                saved.getStatus().name(),
                saved.getBalance(),
                saved.getClient().getIdentityNumber()
        );
    }

    private boolean isValidRib(String rib) {
        String r = rib.replace(" ", "");
        if (r.length() < 10 || r.length() > 34) return false;
        return r.matches("[A-Za-z0-9]+");
    }
}
