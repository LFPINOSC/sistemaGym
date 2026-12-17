package com.gym.sistema.Controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gym.sistema.Entidades.Plan;
import com.gym.sistema.Entidades.ServicioPlan;
import com.gym.sistema.Servicios.PlanServicio;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@Component 
@RestController
@RequestMapping("api/plan")
@SecurityRequirement(name = "bearerAuth")
public class PlanControlador {
    @Autowired 
    private PlanServicio planServicio;

    @GetMapping 
    public ResponseEntity<List<Plan>> getAllPlanes(){
        List<Plan> planes = planServicio.getAllPlanes();
        return ResponseEntity.ok(planes);
    }

    @PostMapping 
    public ResponseEntity<Plan> createPlan(@RequestBody Plan plan){
        Plan nuevoPlan = planServicio.addPlan(plan);
        return ResponseEntity.status(201).body(nuevoPlan);
    }

    @GetMapping ("/{id}")
    public ResponseEntity<Plan> getPlanById(@PathVariable Long id){
        Plan plan = planServicio.getPlanById(id);
        if(plan != null){
            return ResponseEntity.ok(plan);
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{planId}/servicios")
    public ResponseEntity<List<ServicioPlan>> getServiciosDePlan(@PathVariable Long planId) {
        return ResponseEntity.ok(planServicio.getServiciosDePlan(planId));
    }

    @PostMapping("/{planId}/servicios/{servicioId}")
    public ResponseEntity<ServicioPlan> agregarServicioAPlan(
            @PathVariable Long planId,
            @PathVariable Long servicioId) {
        ServicioPlan servicioPlan = planServicio.agregarServicioAPlan(planId, servicioId);
        return ResponseEntity.status(201).body(servicioPlan);
    }

    @DeleteMapping("/{planId}/servicios/{servicioId}")
    public ResponseEntity<Void> quitarServicioDePlan(
            @PathVariable Long planId,
            @PathVariable Long servicioId) {
        planServicio.quitarServicioDePlan(planId, servicioId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> deletePlan(@PathVariable Long id){
        planServicio.deletePlan(id);
        return ResponseEntity.noContent().build();
    }
}
