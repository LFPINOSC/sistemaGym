package com.gym.sistema.Servicios;

import java.math.BigDecimal;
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
        plan.setId(null);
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

    public List<Plan> getPlanesByPrecioRange(BigDecimal precioMin, BigDecimal precioMax){
        return planRepositorio.findByPrecioBetween(precioMin, precioMax);
    }

    public Plan updatePlan(Long id, Plan datos){
        Plan plan = planRepositorio.findById(id).orElse(null);
        if(plan == null){
            return null;
        }
        plan.setNombre(datos.getNombre());
        plan.setDescripcion(datos.getDescripcion());
        plan.setPrecio(datos.getPrecio());
        plan.setDuracion(datos.getDuracion());
        plan.setEstado(datos.getEstado());
        return planRepositorio.save(plan);
    }

    public boolean deletePlan(Long id){
        if(!planRepositorio.existsById(id)){
            return false;
        }
        planRepositorio.deleteById(id);
        return true;
    }
}
