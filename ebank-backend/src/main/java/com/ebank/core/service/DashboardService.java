package com.ebank.core.service;

import com.ebank.core.dto.*;
import com.ebank.core.entity.Account;
import com.ebank.core.entity.Client;
import com.ebank.core.entity.Operation;
import com.ebank.core.repository.AccountRepository;
import com.ebank.core.repository.ClientRepository;
import com.ebank.core.repository.OperationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final ClientRepository clientRepo;
    private final AccountRepository accountRepo;
    private final OperationRepository operationRepo;

    public DashboardResponse getDashboard(Long clientId, Long accountId, int page, int size) {

        Client client = clientRepo.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable"));

        List<Account> accounts = accountRepo.findByClientId(client.getId());
        if (accounts.isEmpty()) {
            throw new IllegalArgumentException("Aucun compte bancaire");
        }

        // Choix du compte :
        // - si accountId fourni: on le prend
        // - sinon: compte le plus récemment mouvementé (UC4)
        Account selected = (accountId != null)
                ? accounts.stream().filter(a -> a.getId().equals(accountId)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Compte introuvable"))
                : pickMostRecentlyMoved(accounts);

        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "operationDate"));
        Page<Operation> opPage = operationRepo.findByAccountIdOrderByOperationDateDesc(selected.getId(), pageable);

        List<OperationDto> operations = opPage.getContent().stream()
                .map(op -> new OperationDto(op.getLabel(), op.getType().name(), op.getOperationDate(), op.getAmount()))
                .toList();

        List<AccountMiniDto> accountList = accounts.stream()
                .map(a -> new AccountMiniDto(a.getId(), a.getRib()))
                .toList();

        return new DashboardResponse(
                accountList,
                selected.getId(),
                selected.getRib(),
                selected.getBalance(),
                opPage.getNumber(),
                opPage.getSize(),
                opPage.getTotalElements(),
                operations
        );
    }

    private Account pickMostRecentlyMoved(List<Account> accounts) {
        return accounts.stream()
                .max(Comparator.comparing(a ->
                                operationRepo.findFirstByAccountIdOrderByOperationDateDesc(a.getId())
                                        .map(Operation::getOperationDate)
                                        .orElse(null),
                        Comparator.nullsFirst(Comparator.naturalOrder())
                ))
                .orElseThrow();
    }
}
