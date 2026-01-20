package com.ebank.core.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransferRequest {

    // Si plusieurs comptes: le front choisit un compte source.
    // On passe l'id (plus fiable) ; le RIB affiché côté UI reste “grisé”.
    @NotNull
    private Long sourceAccountId;

    @NotBlank
    private String destinationRib;

    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal amount;

    @NotBlank
    private String motif;
}
