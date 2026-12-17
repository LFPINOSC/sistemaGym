package com.gym.sistema.Servicios;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.gym.sistema.DTO.AuthResponse;
import com.gym.sistema.DTO.LoginRequest;
import com.gym.sistema.DTO.RegisterRequest;
import com.gym.sistema.Entidades.Usuario;
import com.gym.sistema.Segiridad.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UsuarioService usuarioService;
    private final JwtService jwtService;

    public AuthResponse register(RegisterRequest request) {
        Usuario usuario = usuarioService.register(request);
        return createAuthResponse(usuario.getUsername(), usuario.getPassword());
    }

    public AuthResponse login(LoginRequest request) {
        UserDetails user = (UserDetails) authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getIdentifier(), request.getPassword())
        ).getPrincipal();
        return new AuthResponse(jwtService.generateToken(user), "Bearer", user.getUsername());
    }

    private AuthResponse createAuthResponse(String username, String password) {
        UserDetails user = org.springframework.security.core.userdetails.User
            .withUsername(username)
            .password(password)
            .authorities("ROL_USER")
            .build();
        return new AuthResponse(jwtService.generateToken(user), "Bearer", username);
    }
}
