package com.gym.sistema.Repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gym.sistema.Entidades.ServicioPlan;

public interface PlanServicioRepositorio extends JpaRepository<ServicioPlan, Long> {

    List<ServicioPlan> findByPlanId(Long planId);

    List<ServicioPlan> findByServicioId(Long servicioId);

    boolean existsByPlanIdAndServicioId(Long planId, Long servicioId);
}
