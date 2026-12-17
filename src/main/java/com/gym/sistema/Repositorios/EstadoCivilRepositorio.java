package com.gym.sistema.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gym.sistema.Entidades.EstadoCivil;

public interface EstadoCivilRepositorio extends JpaRepository<EstadoCivil, Long> {
    boolean existsByEstadoCivilIgnoreCase(String estadoCivil);
    boolean existsByEstadoCivilIgnoreCaseAndIdNot(String estadoCivil, Long id);
}
