package com.ebank.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ClientResponse {
    private Long id;
    private String identityNumber;
    private String firstName;
    private String lastName;
    private String email;
    private String postalAddress;

    private String generatedLogin;
    private String generatedPassword; // ⚠️ DEV/TEST uniquement
}
