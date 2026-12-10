package com.gym.sistema.Entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table
@Getter
@Setter

public class Genero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(max = 50, min = 2, message = "El nombre debe tener entre 2 y 50 caracteres")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$", message = "El nombre debe contener solo letras")
    @Column(unique = true)
    private String nombre;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Size(max = 250, min = 5, message = "La descripción debe tener entre 5 y 250 caracteres")
    private String descripcion;

    @NotBlank(message = "El estado no puede estar vacío")
    @Pattern(regexp = "Activo|Inactivo", message = "El estado debe ser Activo o Inactivo")
    @Column(nullable = false, length = 8)
    private String estado;

}
