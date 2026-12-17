package com.gym.sistema.Servicios;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gym.sistema.Entidades.Genero;
import com.gym.sistema.Exception.DuplicateResourceException;
import com.gym.sistema.Exception.ResourceNotFountException;
import com.gym.sistema.Repositorios.ClienteRepositorio;
import com.gym.sistema.Repositorios.GeneroRepositorio;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class GeneroServicio {
    private final GeneroRepositorio generoRepositorio;
    private final ClienteRepositorio clienteRepositorio;

    @Transactional(readOnly = true)
    public List<Genero> getAll() {
        return generoRepositorio.findAll();
    }

    @Transactional(readOnly = true)
    public Genero getById(Long id) {
        return findById(id);
    }

    public Genero create(Genero genero) {
        if (generoRepositorio.existsByNombreIgnoreCase(genero.getNombre())) {
            throw new DuplicateResourceException("Ya existe ese género");
        }
        genero.setId(null);
        return generoRepositorio.save(genero);
    }

    public Genero update(Long id, Genero genero) {
        Genero existente = findById(id);
        if (generoRepositorio.existsByNombreIgnoreCaseAndIdNot(genero.getNombre(), id)) {
            throw new DuplicateResourceException("Ya existe ese género");
        }
        existente.setNombre(genero.getNombre());
        existente.setDescripcion(genero.getDescripcion());
        existente.setEstado(genero.getEstado());
        return generoRepositorio.save(existente);
    }

    public void delete(Long id) {
        Genero genero = findById(id);
        if (clienteRepositorio.existsByGenero_Id(id)) {
            throw new DuplicateResourceException("No se puede eliminar el género porque está asignado a clientes");
        }
        generoRepositorio.delete(genero);
    }

    private Genero findById(Long id) {
        return generoRepositorio.findById(id)
            .orElseThrow(() -> new ResourceNotFountException("No se encontró el género con id " + id));
    }
}
