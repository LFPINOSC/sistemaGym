package com.gym.sistema.Servicios;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gym.sistema.Entidades.EstadoCivil;
import com.gym.sistema.Exception.DuplicateResourceException;
import com.gym.sistema.Exception.ResourceNotFountException;
import com.gym.sistema.Repositorios.ClienteRepositorio;
import com.gym.sistema.Repositorios.EstadoCivilRepositorio;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class EstadoCivilServicio {
    private final EstadoCivilRepositorio estadoCivilRepositorio;
    private final ClienteRepositorio clienteRepositorio;

    @Transactional(readOnly = true)
    public List<EstadoCivil> getAll() {
        return estadoCivilRepositorio.findAll();
    }

    @Transactional(readOnly = true)
    public EstadoCivil getById(Long id) {
        return findById(id);
    }

    public EstadoCivil create(EstadoCivil estadoCivil) {
        if (estadoCivilRepositorio.existsByEstadoCivilIgnoreCase(estadoCivil.getEstadoCivil())) {
            throw new DuplicateResourceException("Ya existe ese estado civil");
        }
        estadoCivil.setId(null);
        return estadoCivilRepositorio.save(estadoCivil);
    }

    public EstadoCivil update(Long id, EstadoCivil estadoCivil) {
        EstadoCivil existente = findById(id);
        if (estadoCivilRepositorio.existsByEstadoCivilIgnoreCaseAndIdNot(estadoCivil.getEstadoCivil(), id)) {
            throw new DuplicateResourceException("Ya existe ese estado civil");
        }
        existente.setEstadoCivil(estadoCivil.getEstadoCivil());
        return estadoCivilRepositorio.save(existente);
    }

    public void delete(Long id) {
        EstadoCivil estadoCivil = findById(id);
        if (clienteRepositorio.existsByEstadoCivil_Id(id)) {
            throw new DuplicateResourceException("No se puede eliminar el estado civil porque está asignado a clientes");
        }
        estadoCivilRepositorio.delete(estadoCivil);
    }

    private EstadoCivil findById(Long id) {
        return estadoCivilRepositorio.findById(id)
            .orElseThrow(() -> new ResourceNotFountException("No se encontró el estado civil con id " + id));
    }
}
