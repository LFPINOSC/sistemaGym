package com.gym.sistema.Repositorios;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gym.sistema.Entidades.Plan;

public interface PlanRepositorio extends JpaRepository<Plan, Long> {
    Plan findByNombre(String nombre);
    List<Plan> findByPrecioBetween(BigDecimal precioMin, BigDecimal precioMax);
}
