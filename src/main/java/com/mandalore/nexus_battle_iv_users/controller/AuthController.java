package com.mandalore.nexus_battle_iv_users.controller;

import com.mandalore.nexus_battle_iv_users.domain.dto.request.LoginRequest;
import com.mandalore.nexus_battle_iv_users.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public String login(@RequestBody LoginRequest loginRequest) {
        return authService.login(loginRequest);
    }

    @PostMapping("/authorize")
    @ResponseStatus(HttpStatus.OK)
    public String authorize(@RequestParam String token, @RequestParam String requiredRole) {
        return authService.authorize(token, requiredRole) ? "Autorizado" : "No autorizado";
    }
}
