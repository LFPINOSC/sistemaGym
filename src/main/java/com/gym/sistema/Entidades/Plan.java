package com.gym.sistema.Entidades;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity 
@Table 
@Setter 
@Getter 
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank (message = "El nombre del plan es obligatorio")
    @Size (min = 3, max = 50,
          message = "El nombre debe tener entre 3 y 50 caracteres")
    private String nombre;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 5, max = 250,
          message = "La descripción debe tener entre 5 y 250 caracteres")
    private String descripcion;

    @NotNull (message = "El precio es obligatorio")
    @DecimalMin (value = "0.01", message = "El precio debe ser mayor que cero")
    @Digits (integer = 8, fraction = 2,
            message = "El precio admite hasta 8 enteros y 2 decimales")
    private BigDecimal  precio;

    @NotNull (message = "La duración es obligatoria")
    @Min (value = 1, message = "La duración mínima es 1 mes")
    @Max (value = 36, message = "La duración máxima es 36 meses")
    private Integer duracion;

    @NotNull(message = "El estado es obligatorio")
    @Min(value = 0, message = "Estado no válido")
    @Max(value = 4, message = "Estado no válido")
    private Integer estado;
}
