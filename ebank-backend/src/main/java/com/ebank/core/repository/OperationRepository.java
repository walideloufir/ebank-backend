package com.ebank.core.repository;

import com.ebank.core.entity.Operation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OperationRepository extends JpaRepository<Operation, Long> {

    Page<Operation> findByAccountIdOrderByOperationDateDesc(Long accountId, Pageable pageable);

    Optional<Operation> findFirstByAccountIdOrderByOperationDateDesc(Long accountId);

    Optional<Operation> findFirstByAccountClientIdOrderByOperationDateDesc(Long clientId);
}
