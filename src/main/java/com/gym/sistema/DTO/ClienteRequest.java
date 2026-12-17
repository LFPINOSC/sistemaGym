package com.gym.sistema.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ClienteRequest {
    @NotBlank(message = "La cédula no puede estar vacía")
    @Pattern(regexp = "^[0-9]+$", message = "La cédula debe contener solo números")
    @Size(min = 10, max = 10, message = "La cédula debe tener 10 dígitos")
    private String cedula;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 4, max = 50, message = "El nombre debe tener entre 4 y 50 caracteres")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$", message = "El nombre debe contener solo letras")
    private String nombre;

    @NotBlank(message = "El apellido no puede estar vacío")
    @Size(min = 2, max = 50, message = "El apellido debe tener entre 2 y 50 caracteres")
    private String apellido;

    @Size(min = 10, max = 100, message = "El correo debe tener entre 10 y 100 caracteres")
    @Email(message = "El correo debe ser válido")
    private String correo;

    private String direccion;

    @Pattern(regexp = "^[0-9]+$", message = "El teléfono debe contener solo números")
    @Size(min = 7, max = 15, message = "El teléfono debe tener entre 7 y 15 caracteres")
    private String telefono;

    private String fechaNacimiento;

    @NotNull(message = "Debe seleccionar un estado civil")
    private Long estadoCivilId;

    @NotNull(message = "Debe seleccionar un género")
    private Long generoId;
}
