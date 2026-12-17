package com.gym.sistema.Servicios;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gym.sistema.Entidades.Plan;
import com.gym.sistema.Entidades.ServicioPlan;
import com.gym.sistema.Entidades.Servicios;
import com.gym.sistema.Exception.DuplicateResourceException;
import com.gym.sistema.Exception.ResourceNotFountException;
import com.gym.sistema.Repositorios.PlanRepositorio;
import com.gym.sistema.Repositorios.ServicioPlanRepositorio;
import com.gym.sistema.Repositorios.ServicioRepositorio;

@Service 
public class PlanServicio {
    private final PlanRepositorio planRepositorio;
    private final ServicioPlanRepositorio servicioPlanRepositorio;
    private final ServicioRepositorio servicioRepositorio;

    public PlanServicio(
            PlanRepositorio planRepositorio,
            ServicioPlanRepositorio servicioPlanRepositorio,
            ServicioRepositorio servicioRepositorio) {
        this.planRepositorio = planRepositorio;
        this.servicioPlanRepositorio = servicioPlanRepositorio;
        this.servicioRepositorio = servicioRepositorio;
    }

    public Plan addPlan(Plan plan){
        return planRepositorio.save(plan);
    }

    public List<Plan> getAllPlanes(){
        return planRepositorio.findAll();
    }

    public Plan getPlanById(Long id){
        return planRepositorio.findById(id).orElse(null);
    }

    public Plan getPlanByNombre(String nombre){
        return planRepositorio.findByNombre(nombre);
    }

    public List<Plan> getPlanesByPrecioRange(Double precioMin, Double precioMax){
        return planRepositorio.findByPrecioBetween(precioMin, precioMax);
    }

    public List<ServicioPlan> getServiciosDePlan(Long planId) {
        requirePlan(planId);
        return servicioPlanRepositorio.findByPlanId(planId);
    }

    public ServicioPlan agregarServicioAPlan(Long planId, Long servicioId) {
        Plan plan = requirePlan(planId);
        Servicios servicio = servicioRepositorio.findById(servicioId)
            .orElseThrow(() -> new ResourceNotFountException("No se encontró el servicio con id " + servicioId));

        if (servicioPlanRepositorio.existsByPlanIdAndServicioId(planId, servicioId)) {
            throw new DuplicateResourceException("El servicio ya está asociado a este plan");
        }

        ServicioPlan servicioPlan = new ServicioPlan();
        servicioPlan.setPlan(plan);
        servicioPlan.setServicio(servicio);
        return servicioPlanRepositorio.save(servicioPlan);
    }

    public void quitarServicioDePlan(Long planId, Long servicioId) {
        requirePlan(planId);
        ServicioPlan servicioPlan = servicioPlanRepositorio.findByPlanIdAndServicioId(planId, servicioId)
            .orElseThrow(() -> new ResourceNotFountException("El servicio no está asociado a este plan"));
        servicioPlanRepositorio.delete(servicioPlan);
    }

    private Plan requirePlan(Long planId) {
        return planRepositorio.findById(planId)
            .orElseThrow(() -> new ResourceNotFountException("No se encontró el plan con id " + planId));
    }

    @Transactional
    public void deletePlan(Long id){
        servicioPlanRepositorio.deleteByPlanId(id);
        planRepositorio.deleteById(id);
    }
}
