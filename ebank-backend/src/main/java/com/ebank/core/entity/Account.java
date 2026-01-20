package com.ebank.core.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_account_rib", columnNames = "rib")
        })
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Account {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 34)
    @NotBlank
    private String rib;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull
    private AccountStatus status;

    @Column(nullable = false, precision = 19, scale = 2)
    @NotNull
    private BigDecimal balance;

    @ManyToOne(optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;
}
