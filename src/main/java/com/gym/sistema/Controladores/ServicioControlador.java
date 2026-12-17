package com.gym.sistema.Controladores;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gym.sistema.Entidades.Servicios;
import com.gym.sistema.Servicios.ServicioServicio;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/servicio")
@SecurityRequirement(name = "bearerAuth")
public class ServicioControlador {

    private final ServicioServicio servicioServicio;

    public ServicioControlador(ServicioServicio servicioServicio) {
        this.servicioServicio = servicioServicio;
    }

    @GetMapping
    public ResponseEntity<List<Servicios>> getAllServicios() {
        return ResponseEntity.ok(servicioServicio.getAllServicios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Servicios> getServicioById(@PathVariable Long id) {
        Servicios servicio = servicioServicio.getServicioById(id);
        if (servicio == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(servicio);
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Servicios>> buscarServicios(
            @RequestParam String nombre) {
        return ResponseEntity.ok(servicioServicio.getServiciosByNombre(nombre));
    }

    @PostMapping
    public ResponseEntity<Servicios> createServicio(@RequestBody Servicios servicio) {
        Servicios nuevoServicio = servicioServicio.addServicio(servicio);
        return ResponseEntity.status(201).body(nuevoServicio);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Servicios> updateServicio(
            @PathVariable Long id,
            @RequestBody Servicios servicio) {
        Servicios actualizado = servicioServicio.updateServicio(id, servicio);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServicio(@PathVariable Long id) {
        if (servicioServicio.getServicioById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        servicioServicio.deleteServicio(id);
        return ResponseEntity.noContent().build();
    }
}
