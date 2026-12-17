package com.gym.sistema.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gym.sistema.Entidades.Genero;

public interface GeneroRepositorio extends JpaRepository<Genero, Long> {
    boolean existsByNombreIgnoreCase(String nombre);
    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);
}
