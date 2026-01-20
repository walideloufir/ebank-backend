package com.ebank.core.repository;

import com.ebank.core.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long> {
    boolean existsByRib(String rib);
    Optional<Account> findByRib(String rib);
    List<Account> findByClientId(Long clientId);
    Optional<Account> findByIdAndClientId(Long id, Long clientId);
}
