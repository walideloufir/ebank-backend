package com.ebank.core.controller;

import com.ebank.core.dto.AccountCreateRequest;
import com.ebank.core.dto.AccountResponse;
import com.ebank.core.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agent/accounts")
@RequiredArgsConstructor
public class AgentAccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> create(@Valid @RequestBody AccountCreateRequest req) {
        return ResponseEntity.ok(accountService.createAccount(req));
    }
}
