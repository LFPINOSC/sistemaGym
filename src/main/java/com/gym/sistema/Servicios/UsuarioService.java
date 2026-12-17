package com.gym.sistema.Servicios;

import java.util.List;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gym.sistema.DTO.AdminUsuarioRequest;
import com.gym.sistema.DTO.PerfilUpdateRequest;
import com.gym.sistema.DTO.RegisterRequest;
import com.gym.sistema.DTO.UsuarioResponse;
import com.gym.sistema.Entidades.NombreRol;
import com.gym.sistema.Entidades.Rol;
import com.gym.sistema.Entidades.Usuario;
import com.gym.sistema.Exception.BadRequestException;
import com.gym.sistema.Exception.DuplicateResourceException;
import com.gym.sistema.Exception.ResourceNotFountException;
import com.gym.sistema.Repositorios.RolRepositorio;
import com.gym.sistema.Repositorios.UsuarioRepositorio;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class UsuarioService {
    private final UsuarioRepositorio usuarioRepositorio;
    private final RolRepositorio rolRepositorio;
    private final PasswordEncoder passwordEncoder;

    public Usuario register(RegisterRequest request) {
        validateNewUser(request.getEmail(), request.getUsername(), request.getCedula());
        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre());
        usuario.setApellido(request.getApellido());
        usuario.setEmail(request.getEmail());
        usuario.setCedula(request.getCedula());
        usuario.setUsername(request.getUsername());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        usuario.setRoles(new HashSet<>(Set.of(getOrCreateRole(NombreRol.ROL_USER))));
        return usuarioRepositorio.save(usuario);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponse> getAll() {
        return usuarioRepositorio.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponse getById(Long id) {
        return toResponse(findUser(id));
    }

    @Transactional(readOnly = true)
    public UsuarioResponse getProfile(String username) {
        return toResponse(findUserByUsername(username));
    }

    public UsuarioResponse createByAdmin(AdminUsuarioRequest request) {
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new BadRequestException("La contraseña es obligatoria al crear un usuario");
        }
        validateNewUser(request.getEmail(), request.getUsername(), request.getCedula());
        Usuario usuario = new Usuario();
        copyFields(request, usuario);
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        usuario.setRoles(resolveRoles(request.getRoles(), true));
        return toResponse(usuarioRepositorio.save(usuario));
    }

    public UsuarioResponse updateByAdmin(Long id, AdminUsuarioRequest request) {
        Usuario usuario = findUser(id);
        validateUniqueFields(request.getEmail(), request.getUsername(), request.getCedula(), id);
        copyFields(request, usuario);
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        if (request.getRoles() != null) {
            usuario.setRoles(resolveRoles(request.getRoles(), false));
        }
        return toResponse(usuarioRepositorio.save(usuario));
    }

    public UsuarioResponse updateProfile(String username, PerfilUpdateRequest request) {
        Usuario usuario = findUserByUsername(username);
        validateUniqueFields(request.getEmail(), usuario.getUsername(), request.getCedula(), usuario.getId());
        usuario.setNombre(request.getNombre());
        usuario.setApellido(request.getApellido());
        usuario.setEmail(request.getEmail());
        usuario.setCedula(request.getCedula());
        return toResponse(usuarioRepositorio.save(usuario));
    }

    public void delete(Long id) {
        usuarioRepositorio.delete(findUser(id));
    }

    private void validateNewUser(String email, String username, String cedula) {
        if (usuarioRepositorio.existsByEmail(email)) {
            throw new DuplicateResourceException("Ya existe un usuario con ese correo");
        }
        if (usuarioRepositorio.existsByUsername(username)) {
            throw new DuplicateResourceException("Ya existe un usuario con ese nombre de usuario");
        }
        if (usuarioRepositorio.existsByCedula(cedula)) {
            throw new DuplicateResourceException("Ya existe un usuario con esa cédula");
        }
    }

    private void validateUniqueFields(String email, String username, String cedula, Long id) {
        if (usuarioRepositorio.existsByEmailAndIdNot(email, id)) {
            throw new DuplicateResourceException("Ya existe un usuario con ese correo");
        }
        if (usuarioRepositorio.existsByUsernameAndIdNot(username, id)) {
            throw new DuplicateResourceException("Ya existe un usuario con ese nombre de usuario");
        }
        if (usuarioRepositorio.existsByCedulaAndIdNot(cedula, id)) {
            throw new DuplicateResourceException("Ya existe un usuario con esa cédula");
        }
    }

    private Usuario findUser(Long id) {
        return usuarioRepositorio.findById(id)
            .orElseThrow(() -> new ResourceNotFountException("No se encontró el usuario con id " + id));
    }

    private Usuario findUserByUsername(String username) {
        return usuarioRepositorio.findByUsername(username)
            .orElseThrow(() -> new ResourceNotFountException("No se encontró el usuario " + username));
    }

    private Rol getOrCreateRole(NombreRol nombre) {
        return rolRepositorio.findByNombre(nombre).orElseGet(() -> {
            Rol rol = new Rol();
            rol.setNombre(nombre);
            return rolRepositorio.save(rol);
        });
    }

    private Set<Rol> resolveRoles(Set<NombreRol> nombres, boolean defaultUserRole) {
        if (nombres == null || nombres.isEmpty()) {
            if (defaultUserRole) {
                return new HashSet<>(Set.of(getOrCreateRole(NombreRol.ROL_USER)));
            }
            throw new BadRequestException("El usuario debe tener al menos un rol");
        }
        return nombres.stream().map(this::getOrCreateRole).collect(Collectors.toSet());
    }

    private void copyFields(AdminUsuarioRequest request, Usuario usuario) {
        usuario.setNombre(request.getNombre());
        usuario.setApellido(request.getApellido());
        usuario.setEmail(request.getEmail());
        usuario.setCedula(request.getCedula());
        usuario.setUsername(request.getUsername());
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        Set<NombreRol> roles = usuario.getRoles().stream()
            .map(Rol::getNombre)
            .collect(Collectors.toSet());
        return new UsuarioResponse(
            usuario.getId(),
            usuario.getNombre(),
            usuario.getApellido(),
            usuario.getEmail(),
            usuario.getCedula(),
            usuario.getUsername(),
            roles
        );
    }
}
