package com.gym.sistema.DTO;

import java.util.Set;

import com.gym.sistema.Entidades.NombreRol;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AdminUsuarioRequest {
    @NotBlank
    private String nombre;

    @NotBlank
    private String apellido;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String cedula;

    @NotBlank
    private String username;

    @Size(min = 8)
    private String password;

    private Set<NombreRol> roles;
}
