package com.ebank.core.controller;

import com.ebank.core.dto.ClientCreateRequest;
import com.ebank.core.dto.ClientResponse;
import com.ebank.core.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agent/clients")
@RequiredArgsConstructor
public class AgentClientController {

    private final ClientService clientService;

    @PostMapping
    public ResponseEntity<ClientResponse> create(@Valid @RequestBody ClientCreateRequest req) {
        return ResponseEntity.ok(clientService.createClient(req));
    }
}
