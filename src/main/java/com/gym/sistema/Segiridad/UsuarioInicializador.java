package com.gym.sistema.Segiridad;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.gym.sistema.Entidades.NombreRol;
import com.gym.sistema.Entidades.Rol;
import com.gym.sistema.Entidades.Usuario;
import com.gym.sistema.Repositorios.RolRepositorio;
import com.gym.sistema.Repositorios.UsuarioRepositorio;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UsuarioInicializador implements ApplicationRunner {
    private static final Logger LOGGER = LoggerFactory.getLogger(UsuarioInicializador.class);

    private final UsuarioRepositorio usuarioRepositorio;
    private final RolRepositorio rolRepositorio;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.bootstrap.enabled:false}")
    private boolean enabled;

    @Value("${app.bootstrap.admin.username:admin}")
    private String adminUsername;

    @Value("${app.bootstrap.admin.email:admin@gym.invalid}")
    private String adminEmail;

    @Value("${app.bootstrap.admin.password:}")
    private String adminPassword;

    @Value("${app.bootstrap.user.username:user}")
    private String userUsername;

    @Value("${app.bootstrap.user.email:user@gym.invalid}")
    private String userEmail;

    @Value("${app.bootstrap.user.password:}")
    private String userPassword;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (!enabled) {
            LOGGER.info("Inicialización de ADMIN y USER deshabilitada; configure BOOTSTRAP_USERS_ENABLED=true para activarla.");
            return;
        }

        validateConfiguration();
        ensureAccount(adminUsername, adminEmail, adminPassword, "Administrador", NombreRol.ROL_ADMIN);
        ensureAccount(userUsername, userEmail, userPassword, "Usuario", NombreRol.ROL_USER);
    }

    private void validateConfiguration() {
        requireValue(adminUsername, "BOOTSTRAP_ADMIN_USERNAME");
        requireValue(adminEmail, "BOOTSTRAP_ADMIN_EMAIL");
        requirePassword(adminPassword, "BOOTSTRAP_ADMIN_PASSWORD");
        requireValue(userUsername, "BOOTSTRAP_USER_USERNAME");
        requireValue(userEmail, "BOOTSTRAP_USER_EMAIL");
        requirePassword(userPassword, "BOOTSTRAP_USER_PASSWORD");

        if (adminUsername.equalsIgnoreCase(userUsername) || adminEmail.equalsIgnoreCase(userEmail)) {
            throw new IllegalStateException("Las credenciales de ADMIN y USER deben ser distintas");
        }
    }

    private void requireValue(String value, String propertyName) {
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(propertyName + " es obligatorio cuando BOOTSTRAP_USERS_ENABLED=true");
        }
    }

    private void requirePassword(String password, String propertyName) {
        requireValue(password, propertyName);
        if (password.length() < 8) {
            throw new IllegalStateException(propertyName + " debe tener al menos 8 caracteres");
        }
    }

    private void ensureAccount(
            String username, String email, String rawPassword, String nombre, NombreRol nombreRol) {
        Rol rol = findOrCreateRole(nombreRol);
        Optional<Usuario> byUsername = usuarioRepositorio.findByUsername(username);
        Optional<Usuario> byEmail = usuarioRepositorio.findByEmail(email);

        if (byUsername.isPresent() && byEmail.isPresent()
                && !Objects.equals(byUsername.get().getId(), byEmail.get().getId())) {
            throw new IllegalStateException("El usuario o correo configurado ya pertenece a cuentas distintas");
        }

        Usuario usuarioExistente = byUsername.orElseGet(() -> byEmail.orElse(null));
        if (usuarioExistente != null) {
            if (!username.equals(usuarioExistente.getUsername()) || !email.equals(usuarioExistente.getEmail())) {
                throw new IllegalStateException("El usuario y correo configurados no pertenecen a la misma cuenta");
            }
            if (usuarioExistente.getRoles().add(rol)) {
                usuarioRepositorio.save(usuarioExistente);
            }
            return;
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setApellido("Inicial");
        usuario.setEmail(email);
        usuario.setUsername(username);
        usuario.setPassword(passwordEncoder.encode(rawPassword));
        usuario.setRoles(new HashSet<>(java.util.Set.of(rol)));
        usuarioRepositorio.save(usuario);
    }

    private Rol findOrCreateRole(NombreRol nombre) {
        return rolRepositorio.findByNombre(nombre).orElseGet(() -> {
            Rol rol = new Rol();
            rol.setNombre(nombre);
            return rolRepositorio.save(rol);
        });
    }
}
