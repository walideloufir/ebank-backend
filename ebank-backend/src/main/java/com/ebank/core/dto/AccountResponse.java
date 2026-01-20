package com.ebank.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class AccountResponse {
    private Long id;
    private String rib;
    private String status;
    private BigDecimal balance;
    private String clientIdentityNumber;
}
