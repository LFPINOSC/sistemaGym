package com.gym.sistema.Entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity 
@Table 
@Getter 
@Setter 
public class Cliente{
    @Id 
    @GeneratedValue(strategy  = GenerationType.IDENTITY)
    private Long id;

    @NotBlank (message = "La cédula no puede estar vacía")
    @Pattern (regexp = "^[0-9]+$", message = "La cédula debe contener solo números")
    @Size (max=10,min=10, message = "La cédula debe tener 10 dígitos")
    @Column (unique = true)
    private String cedula;

    @NotBlank (message = "La nombre no puede estar vacía")
    @Size (max=50,min=4, message = "El nombre debe tener entre 2 y 50 caracteres")
    @Pattern (regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$", message = "El nombre debe contener solo letras")
    private String nombre;

    @NotBlank (message = "La apellido no puede estar vacía")
    @Size (max=50,min=2, message = "El apellido debe tener entre 2 y 50 caracteres")
    private String apellido;
    
    @Size (max=100,min=10, message = "El correo debe tener entre 10 y 100 caracteres")
    @Email(message = "El correo debe ser válido")
    @Column (unique = true)
    private String correo;


    private String direccion;


    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "estado_civil_id")
    private EstadoCivil estadoCivil;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "genero_id")
    private Genero genero;


    @Pattern (regexp = "^[0-9]+$", message = "El teléfono debe contener solo números")
    @Size (max=15,min=7, message = "El teléfono debe tener entre 7 y 15 caracteres")
    private String telefono;

    
    private String fechaNacimiento;
}
