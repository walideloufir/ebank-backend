package com.ebank.core.controller;

import com.ebank.core.dto.LoginRequest;
import com.ebank.core.dto.LoginResponse;
import com.ebank.core.security.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest req) {
        try {
            Authentication auth = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.getLogin(), req.getPassword())
            );

            String token = jwtService.generateToken(
                    (org.springframework.security.core.userdetails.UserDetails) auth.getPrincipal()
            );

            String role = auth.getAuthorities().stream()
                    .findFirst()
                    .map(a -> a.getAuthority())
                    .orElse("ROLE_UNKNOWN");

            return ResponseEntity.ok(new LoginResponse(token, role));

        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401)
                    .body(new LoginResponse(null, "Login ou mot de passe erronés"));
        }
    }
}
