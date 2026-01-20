package com.ebank.core.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "clients",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_client_identity", columnNames = "identityNumber"),
                @UniqueConstraint(name = "uk_client_email", columnNames = "email")
        })
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Client {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // RG_4 : identité unique
    @Column(nullable = false, length = 50)
    @NotBlank
    private String identityNumber;

    // RG_5 : nom/prénom/date anniversaire/email/adresse postale obligatoires
    @Column(nullable = false)
    @NotBlank
    private String firstName;

    @Column(nullable = false)
    @NotBlank
    private String lastName;

    @Column(nullable = false)
    @NotNull
    private LocalDate birthDate;

    // RG_6 : email unique + format
    @Column(nullable = false)
    @NotBlank
    @Email
    private String email;

    @Column(nullable = false)
    @NotBlank
    private String postalAddress;

    // lien vers User (login/mdp envoyés au client RG_7)
    @OneToOne(optional = false, cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
}
