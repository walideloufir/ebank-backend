package com.ebank.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
public class DashboardResponse {
    private List<AccountMiniDto> accounts;   // liste déroulante
    private Long selectedAccountId;
    private String rib;                      // RIB affiché
    private BigDecimal balance;              // solde affiché
    private int page;
    private int size;
    private long totalOperations;
    private List<OperationDto> operations;   // 10 dernières + pagination
}
