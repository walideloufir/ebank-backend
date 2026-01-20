package com.ebank.core.controller;

import com.ebank.core.dto.DashboardResponse;
import com.ebank.core.entity.Client;
import com.ebank.core.repository.ClientRepository;
import com.ebank.core.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/client/dashboard")
@RequiredArgsConstructor
public class ClientDashboardController {

    private final ClientRepository clientRepo;
    private final DashboardService dashboardService;

    @GetMapping
    public DashboardResponse dashboard(Authentication authentication,
                                       @RequestParam(required = false) Long accountId,
                                       @RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "10") int size) {

        String login = authentication.getName(); // username dans le JWT
        Client client = clientRepo.findByUserLogin(login)
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable"));

        return dashboardService.getDashboard(client.getId(), accountId, page, size);
    }
}
