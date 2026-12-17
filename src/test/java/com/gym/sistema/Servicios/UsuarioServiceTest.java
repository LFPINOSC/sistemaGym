package com.gym.sistema.Servicios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.gym.sistema.DTO.RegisterRequest;
import com.gym.sistema.Entidades.NombreRol;
import com.gym.sistema.Entidades.Rol;
import com.gym.sistema.Entidades.Usuario;
import com.gym.sistema.Exception.DuplicateResourceException;
import com.gym.sistema.Repositorios.RolRepositorio;
import com.gym.sistema.Repositorios.UsuarioRepositorio;

class UsuarioServiceTest {
    private final UsuarioRepositorio usuarioRepositorio = mock(UsuarioRepositorio.class);
    private final RolRepositorio rolRepositorio = mock(RolRepositorio.class);
    private final PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
    private final UsuarioService usuarioService =
        new UsuarioService(usuarioRepositorio, rolRepositorio, passwordEncoder);

    @Test
    void registerEncodesPasswordAndAssignsOnlyUserRole() {
        RegisterRequest request = new RegisterRequest();
        request.setNombre("Ana");
        request.setApellido("Lopez");
        request.setEmail("ana@example.com");
        request.setCedula("1234567890");
        request.setUsername("ana");
        request.setPassword("password123");

        Rol userRole = new Rol();
        userRole.setNombre(NombreRol.ROL_USER);
        when(rolRepositorio.findByNombre(NombreRol.ROL_USER)).thenReturn(Optional.of(userRole));
        when(passwordEncoder.encode("password123")).thenReturn("encoded-password");
        when(usuarioRepositorio.save(any(Usuario.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Usuario created = usuarioService.register(request);

        assertEquals("encoded-password", created.getPassword());
        assertEquals(1, created.getRoles().size());
        assertEquals(NombreRol.ROL_USER, created.getRoles().iterator().next().getNombre());
    }

    @Test
    void registerRejectsDuplicateEmail() {
        RegisterRequest request = new RegisterRequest();
        request.setEmail("ana@example.com");
        request.setUsername("ana");
        request.setCedula("1234567890");
        when(usuarioRepositorio.existsByEmail("ana@example.com")).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> usuarioService.register(request));
        verify(usuarioRepositorio, never()).save(any(Usuario.class));
    }
}
