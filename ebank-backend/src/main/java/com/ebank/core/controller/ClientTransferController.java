package com.ebank.core.controller;

import com.ebank.core.dto.TransferRequest;
import com.ebank.core.dto.TransferResponse;
import com.ebank.core.service.TransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/client/transfers")
@RequiredArgsConstructor
public class ClientTransferController {

    private final TransferService transferService;

    @PostMapping
    public TransferResponse transfer(Authentication authentication,
                                     @Valid @RequestBody TransferRequest req) {
        return transferService.transfer(authentication.getName(), req);
    }
}
