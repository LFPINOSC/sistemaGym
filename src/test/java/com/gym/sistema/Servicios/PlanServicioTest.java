package com.gym.sistema.Servicios;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;

import com.gym.sistema.Entidades.Plan;
import com.gym.sistema.Entidades.ServicioPlan;
import com.gym.sistema.Entidades.Servicios;
import com.gym.sistema.Exception.DuplicateResourceException;
import com.gym.sistema.Repositorios.PlanRepositorio;
import com.gym.sistema.Repositorios.ServicioPlanRepositorio;
import com.gym.sistema.Repositorios.ServicioRepositorio;

class PlanServicioTest {
    private final PlanRepositorio planRepositorio = mock(PlanRepositorio.class);
    private final ServicioPlanRepositorio servicioPlanRepositorio = mock(ServicioPlanRepositorio.class);
    private final ServicioRepositorio servicioRepositorio = mock(ServicioRepositorio.class);
    private final PlanServicio planServicio =
        new PlanServicio(planRepositorio, servicioPlanRepositorio, servicioRepositorio);

    @Test
    void agregaUnServicioExistenteAlPlan() {
        Plan plan = new Plan();
        Servicios servicio = new Servicios();
        when(planRepositorio.findById(1L)).thenReturn(Optional.of(plan));
        when(servicioRepositorio.findById(2L)).thenReturn(Optional.of(servicio));
        when(servicioPlanRepositorio.existsByPlanIdAndServicioId(1L, 2L)).thenReturn(false);
        when(servicioPlanRepositorio.save(any(ServicioPlan.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        ServicioPlan result = planServicio.agregarServicioAPlan(1L, 2L);

        assertSame(plan, result.getPlan());
        assertSame(servicio, result.getServicio());
    }

    @Test
    void rechazaUnServicioQueYaPerteneceAlPlan() {
        when(planRepositorio.findById(1L)).thenReturn(Optional.of(new Plan()));
        when(servicioRepositorio.findById(2L)).thenReturn(Optional.of(new Servicios()));
        when(servicioPlanRepositorio.existsByPlanIdAndServicioId(1L, 2L)).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> planServicio.agregarServicioAPlan(1L, 2L));
        verify(servicioPlanRepositorio, never()).save(any(ServicioPlan.class));
    }
}
