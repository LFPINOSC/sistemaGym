package com.gym.sistema.Servicios;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import com.gym.sistema.Entidades.Servicios;
import com.gym.sistema.Repositorios.ServicioRepositorio;

@Service
public class ServicioServicio implements CommandLineRunner {

    private final ServicioRepositorio servicioRepositorio;

    public ServicioServicio(ServicioRepositorio servicioRepositorio) {
        this.servicioRepositorio = servicioRepositorio;
    }

    public Servicios addServicio(Servicios servicio) {
        return servicioRepositorio.save(servicio);
    }

    public List<Servicios> getAllServicios() {
        return servicioRepositorio.findAll();
    }

    public Servicios getServicioById(Long id) {
        if (id == null) {
            return null;
        }
        return servicioRepositorio.findById(id).orElse(null);
    }

    public Servicios getServicioByNombre(String nombre) {
        return servicioRepositorio.findByNombre(nombre);
    }

    public List<Servicios> getServiciosByNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return List.of();
        }
        return servicioRepositorio.findByNombreContainingIgnoreCase(nombre);
    }

    public Servicios getServicioByDescripcion(String descripcion) {
        return servicioRepositorio.findByDescripcion(descripcion);
    }

    public Servicios getServicioByEstado(Integer estado) {
        return servicioRepositorio.findByEstado(estado);
    }

    public Servicios updateServicio(Long id, Servicios servicio) {
        if (id == null || !servicioRepositorio.existsById(id)) {
            return null;
        }

        servicio.setId(id);
        return servicioRepositorio.save(servicio);
    }

    public void deleteServicio(Long id) {
        if (id != null) {
            servicioRepositorio.deleteById(id);
        }
    }

    @Override
    public void run(String... args) {
        List<Servicios> serviciosIniciales = List.of(
                crearServicio("Entrenador personal",
                        "Acompanamiento individual con un entrenador durante tus rutinas."),
                crearServicio("Asesoria nutricional",
                        "Orientacion nutricional para apoyar tus objetivos de bienestar."),
                crearServicio("Clases grupales",
                        "Sesiones de ejercicio dirigidas para entrenar en grupo."),
                crearServicio("Spinning",
                        "Entrenamiento cardiovascular en bicicleta estacionaria."),
                crearServicio("Yoga",
                        "Clases de flexibilidad, equilibrio y relajacion."),
                crearServicio("Evaluacion fisica",
                        "Valoracion inicial para conocer tu condicion y progreso fisico."));

        for (Servicios servicio : serviciosIniciales) {
            if (servicioRepositorio.findByNombre(servicio.getNombre()) == null) {
                servicioRepositorio.save(servicio);
            }
        }
    }

    private Servicios crearServicio(String nombre, String descripcion) {
        Servicios servicio = new Servicios();
        servicio.setNombre(nombre);
        servicio.setDescripcion(descripcion);
        servicio.setEstado(4);
        return servicio;
    }
}
