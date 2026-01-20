package com.ebank.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class TransferResponse {
    private String sourceRib;
    private String destinationRib;
    private BigDecimal amount;
    private String motif;
    private LocalDateTime date;
    private BigDecimal sourceNewBalance;
    private BigDecimal destinationNewBalance;
}
