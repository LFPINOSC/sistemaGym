package com.gym.sistema.Repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gym.sistema.Entidades.ServicioPlan;

public interface ServicioPlanRepositorio extends JpaRepository<ServicioPlan, Long> {

    List<ServicioPlan> findByPlanId(Long planId);

    List<ServicioPlan> findByServicioId(Long servicioId);

    java.util.Optional<ServicioPlan> findByPlanIdAndServicioId(Long planId, Long servicioId);

    boolean existsByPlanIdAndServicioId(Long planId, Long servicioId);

    void deleteByPlanId(Long planId);
}
