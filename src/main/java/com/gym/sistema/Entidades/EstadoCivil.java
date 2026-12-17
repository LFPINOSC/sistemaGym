package com.gym.sistema.Entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity 
@Table 
@Setter 
@Getter 
public class EstadoCivil {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El estado civil no puede estar vacío")
    @Size(max = 50, message = "El estado civil no puede superar 50 caracteres")
    @Column(unique = true, nullable = false, length = 50)
    private String estadoCivil;
}
