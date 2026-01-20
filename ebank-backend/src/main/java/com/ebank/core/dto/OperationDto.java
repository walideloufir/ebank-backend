package com.ebank.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class OperationDto {
    private String label;
    private String type;
    private LocalDateTime date;
    private BigDecimal amount;
}
