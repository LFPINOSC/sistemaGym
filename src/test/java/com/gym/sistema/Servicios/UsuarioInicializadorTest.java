package com.gym.sistema.Servicios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;

import com.gym.sistema.Entidades.NombreRol;
import com.gym.sistema.Entidades.Rol;
import com.gym.sistema.Entidades.Usuario;
import com.gym.sistema.Repositorios.RolRepositorio;
import com.gym.sistema.Repositorios.UsuarioRepositorio;
import com.gym.sistema.Segiridad.UsuarioInicializador;

class UsuarioInicializadorTest {
    private final UsuarioRepositorio usuarioRepositorio = mock(UsuarioRepositorio.class);
    private final RolRepositorio rolRepositorio = mock(RolRepositorio.class);
    private final PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
    private final UsuarioInicializador inicializador =
        new UsuarioInicializador(usuarioRepositorio, rolRepositorio, passwordEncoder);

    @Test
    void createsAdminAndUserWithEncodedPasswordsAndExpectedRoles() {
        configure("admin", "admin@gym.invalid", "admin-pass-123", "user", "user@gym.invalid", "user-pass-123");
        when(usuarioRepositorio.findByUsername(any())).thenReturn(Optional.empty());
        when(usuarioRepositorio.findByEmail(any())).thenReturn(Optional.empty());
        when(rolRepositorio.findByNombre(any())).thenReturn(Optional.empty());
        when(rolRepositorio.save(any(Rol.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(passwordEncoder.encode(any())).thenAnswer(invocation -> "encoded-" + invocation.getArgument(0));
        when(usuarioRepositorio.save(any(Usuario.class))).thenAnswer(invocation -> invocation.getArgument(0));

        inicializador.run(null);

        var captor = org.mockito.ArgumentCaptor.forClass(Usuario.class);
        verify(usuarioRepositorio, times(2)).save(captor.capture());
        assertEquals(NombreRol.ROL_ADMIN, captor.getAllValues().get(0).getRoles().iterator().next().getNombre());
        assertEquals(NombreRol.ROL_USER, captor.getAllValues().get(1).getRoles().iterator().next().getNombre());
        assertEquals("encoded-admin-pass-123", captor.getAllValues().get(0).getPassword());
        assertEquals("encoded-user-pass-123", captor.getAllValues().get(1).getPassword());
    }

    private void configure(
            String adminUsername, String adminEmail, String adminPassword,
            String userUsername, String userEmail, String userPassword) {
        ReflectionTestUtils.setField(inicializador, "enabled", true);
        ReflectionTestUtils.setField(inicializador, "adminUsername", adminUsername);
        ReflectionTestUtils.setField(inicializador, "adminEmail", adminEmail);
        ReflectionTestUtils.setField(inicializador, "adminPassword", adminPassword);
        ReflectionTestUtils.setField(inicializador, "userUsername", userUsername);
        ReflectionTestUtils.setField(inicializador, "userEmail", userEmail);
        ReflectionTestUtils.setField(inicializador, "userPassword", userPassword);
    }
}
