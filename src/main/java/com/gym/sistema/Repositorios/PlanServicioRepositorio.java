package com.gym.sistema.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gym.sistema.Entidades.ServicioPlan;

public interface PlanServicioRepositorio extends JpaRepository<ServicioPlan, Long> {

}
