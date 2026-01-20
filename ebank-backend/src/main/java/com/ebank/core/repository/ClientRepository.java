package com.ebank.core.repository;

import com.ebank.core.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface ClientRepository extends JpaRepository<Client, Long> {
    boolean existsByIdentityNumber(String identityNumber);
    boolean existsByEmail(String email);
    Optional<Client> findByIdentityNumber(String identityNumber);
    Optional<Client> findByUserLogin(String login);
}
