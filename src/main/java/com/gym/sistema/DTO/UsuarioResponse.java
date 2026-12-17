package com.gym.sistema.DTO;

import java.util.Set;

import com.gym.sistema.Entidades.NombreRol;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UsuarioResponse {
    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private String cedula;
    private String username;
    private Set<NombreRol> roles;
}
