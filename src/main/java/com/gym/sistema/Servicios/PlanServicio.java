package com.gym.sistema.Servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gym.sistema.Entidades.Plan;
import com.gym.sistema.Repositorios.PlanRepositorio;

@Service 
public class PlanServicio {
    @Autowired 
    private PlanRepositorio planRepositorio;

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
    public void deletePlan(Long id){
        planRepositorio.deleteById(id);
    }
}
