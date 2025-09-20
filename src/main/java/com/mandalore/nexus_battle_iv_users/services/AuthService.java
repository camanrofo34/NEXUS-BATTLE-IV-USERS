package com.mandalore.nexus_battle_iv_users.services;

import com.mandalore.nexus_battle_iv_users.domain.User;
import com.mandalore.nexus_battle_iv_users.domain.dto.request.LoginRequest;
import com.mandalore.nexus_battle_iv_users.domain.exceptions.InvalidCredentialsException;
import com.mandalore.nexus_battle_iv_users.domain.exceptions.UserNotFoundException;
import com.mandalore.nexus_battle_iv_users.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    public AuthService(JwtService jwtService, UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    public String login(LoginRequest loginRequest) {
        String username = loginRequest.getUsername();
        User user = userRepository.findByUsername(username).orElseThrow(
                () -> new UserNotFoundException("Usuario no encontrado con el apodo de: " + username)
        );

        if (bCryptPasswordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            return jwtService.generateToken(username);
        } else {
            throw new InvalidCredentialsException("Usuario o contraseña inválidos");
        }
    }

    public boolean authorize(String token, String requiredRole) {
        String username = jwtService.getUsernameFromToken(token);
        User user = userRepository.findByUsername(username).orElseThrow(
                () -> new UserNotFoundException("Usuario no encontrado con el apodo de: " + username)
        );
        return user.getRoles().stream().anyMatch(role -> role.getRoleName().equals(requiredRole)) && user.isActive();
    }

}
