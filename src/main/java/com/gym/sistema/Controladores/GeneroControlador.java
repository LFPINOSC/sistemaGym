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

import com.gym.sistema.Entidades.Genero;
import com.gym.sistema.Servicios.GeneroServicio;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/genero")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
@Validated
public class GeneroControlador {
    private final GeneroServicio generoServicio;

    @GetMapping
    public ResponseEntity<List<Genero>> getAll() {
        return ResponseEntity.ok(generoServicio.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Genero> getById(@PathVariable Long id) {
        return ResponseEntity.ok(generoServicio.getById(id));
    }

    @PostMapping
    public ResponseEntity<Genero> create(@Valid @RequestBody Genero genero) {
        return ResponseEntity.status(HttpStatus.CREATED).body(generoServicio.create(genero));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Genero> update(
            @PathVariable Long id, @Valid @RequestBody Genero genero) {
        return ResponseEntity.ok(generoServicio.update(id, genero));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        generoServicio.delete(id);
        return ResponseEntity.noContent().build();
    }
}
