package com.gym.sistema.Segiridad;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.gym.sistema.Entidades.Usuario;
import com.gym.sistema.Repositorios.UsuarioRepositorio;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class CustomUserDetailsService implements UserDetailsService {
    
    private final UsuarioRepositorio usuarioRepositorio;

    @Override
    public UserDetails loadUserByUsername(String username) {
        Usuario usuario = usuarioRepositorio
            .findByEmailOrUsername(username, username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
        return org.springframework.security.core.userdetails.User
             .withUsername(usuario.getUsername())
             .password(usuario.getPassword())
             .authorities(
                usuario.getRoles().stream()
                .map(rol -> rol.getNombre().name())
                .toArray(String[]::new)
             )
             .build();
    }
}
