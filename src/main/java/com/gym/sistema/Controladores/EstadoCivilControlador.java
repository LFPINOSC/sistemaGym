package com.gym.sistema.Controladores;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gym.sistema.Entidades.EstadoCivil;
import com.gym.sistema.Servicios.EstadoCivilServicio;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/estado-civil")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
@Validated
public class EstadoCivilControlador {
    private final EstadoCivilServicio estadoCivilServicio;

    @GetMapping
    public ResponseEntity<List<EstadoCivil>> getAll() {
        return ResponseEntity.ok(estadoCivilServicio.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstadoCivil> getById(@PathVariable Long id) {
        return ResponseEntity.ok(estadoCivilServicio.getById(id));
    }

    @PostMapping
    public ResponseEntity<EstadoCivil> create(@Valid @RequestBody EstadoCivil estadoCivil) {
        return ResponseEntity.status(HttpStatus.CREATED).body(estadoCivilServicio.create(estadoCivil));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstadoCivil> update(
            @PathVariable Long id, @Valid @RequestBody EstadoCivil estadoCivil) {
        return ResponseEntity.ok(estadoCivilServicio.update(id, estadoCivil));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        estadoCivilServicio.delete(id);
        return ResponseEntity.noContent().build();
    }
}
