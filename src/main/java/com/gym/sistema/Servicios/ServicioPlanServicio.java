package com.gym.sistema.Servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gym.sistema.Entidades.ServicioPlan;
import com.gym.sistema.Repositorios.PlanServicioRepositorio;

@Service
public class ServicioPlanServicio {

    private final PlanServicioRepositorio planServicioRepositorio;

    public ServicioPlanServicio(PlanServicioRepositorio planServicioRepositorio) {
        this.planServicioRepositorio = planServicioRepositorio;
    }

    public ServicioPlan addServicioPlan(ServicioPlan servicioPlan) {
        validarServicioPlan(servicioPlan);
        return planServicioRepositorio.save(servicioPlan);
    }

    public List<ServicioPlan> getAllServiciosPlan() {
        return planServicioRepositorio.findAll();
    }

    public ServicioPlan getServicioPlanById(Long id) {
        return planServicioRepositorio.findById(id).orElse(null);
    }

    public List<ServicioPlan> getServiciosPlanByPlanId(Long planId) {
        if (planId == null) {
            return List.of();
        }
        return planServicioRepositorio.findByPlanId(planId);
    }

    public List<ServicioPlan> getServiciosPlanByServicioId(Long servicioId) {
        if (servicioId == null) {
            return List.of();
        }
        return planServicioRepositorio.findByServicioId(servicioId);
    }

    public ServicioPlan updateServicioPlan(Long id, ServicioPlan servicioPlan) {
        if (id == null || !planServicioRepositorio.existsById(id)) {
            return null;
        }

        validarServicioPlan(servicioPlan);
        servicioPlan.setId(id);
        return planServicioRepositorio.save(servicioPlan);
    }

    public void deleteServicioPlan(Long id) {
        if (id != null) {
            planServicioRepositorio.deleteById(id);
        }
    }

    private void validarServicioPlan(ServicioPlan servicioPlan) {
        if (servicioPlan == null
                || servicioPlan.getPlan() == null
                || servicioPlan.getPlan().getId() == null
                || servicioPlan.getServicio() == null
                || servicioPlan.getServicio().getId() == null) {
            throw new IllegalArgumentException("Debe seleccionar un plan y un servicio");
        }
    }
}
