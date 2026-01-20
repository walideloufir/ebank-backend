package com.ebank.core.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AccountCreateRequest {
    @NotBlank private String rib;
    @NotBlank private String identityNumber;
}
