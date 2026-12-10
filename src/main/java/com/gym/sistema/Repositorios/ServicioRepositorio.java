package com.gym.sistema.Repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gym.sistema.Entidades.Servicios;

public interface ServicioRepositorio extends JpaRepository<Servicios, Long> {
    Servicios findByNombre(String nombre);
    List<Servicios> findByNombreContainingIgnoreCase(String nombre);
    Servicios findByDescripcion(String descripcion);
    Servicios findByEstado(Integer estado);
}
