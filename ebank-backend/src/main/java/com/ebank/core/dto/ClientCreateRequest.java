package com.ebank.core.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ClientCreateRequest {
    @NotBlank private String identityNumber;
    @NotBlank private String firstName;
    @NotBlank private String lastName;
    @NotNull  private LocalDate birthDate;
    @NotBlank @Email private String email;
    @NotBlank private String postalAddress;
}
