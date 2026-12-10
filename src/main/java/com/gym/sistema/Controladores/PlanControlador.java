package com.gym.sistema.Controladores;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gym.sistema.Entidades.Plan;
import com.gym.sistema.Servicios.PlanServicio;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/plan")
public class PlanControlador {
    @Autowired
    private PlanServicio planServicio;

    // READ - todos
    @GetMapping
    public ResponseEntity<List<Plan>> getAllPlanes(){
        return ResponseEntity.ok(planServicio.getAllPlanes());
    }

    // READ - por id
    @GetMapping("/{id}")
    public ResponseEntity<Plan> getPlanById(@PathVariable Long id){
        Plan plan = planServicio.getPlanById(id);
        if(plan != null){
            return ResponseEntity.ok(plan);
        }
        return ResponseEntity.notFound().build();
    }

    // READ - por nombre: GET /api/plan/nombre/Mensual
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<Plan> getPlanByNombre(@PathVariable String nombre){
        Plan plan = planServicio.getPlanByNombre(nombre);
        if(plan != null){
            return ResponseEntity.ok(plan);
        }
        return ResponseEntity.notFound().build();
    }

    // READ - por rango de precio: GET /api/plan/precio?min=10&max=50
    @GetMapping("/precio")
    public ResponseEntity<List<Plan>> getPlanesByPrecio(@RequestParam BigDecimal min,
                                                        @RequestParam BigDecimal max){
        return ResponseEntity.ok(planServicio.getPlanesByPrecioRange(min, max));
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Plan> createPlan(@Valid @RequestBody Plan plan){
        Plan nuevoPlan = planServicio.addPlan(plan);
        return ResponseEntity.status(201).body(nuevoPlan);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Plan> updatePlan(@PathVariable Long id, @Valid @RequestBody Plan plan){
        Plan actualizado = planServicio.updatePlan(id, plan);
        if(actualizado != null){
            return ResponseEntity.ok(actualizado);
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlan(@PathVariable Long id){
        if(planServicio.deletePlan(id)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
