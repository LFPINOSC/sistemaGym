package com.gym.sistema.Servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gym.sistema.DTO.ClienteRequest;
import com.gym.sistema.Entidades.Cliente;
import com.gym.sistema.Exception.DuplicateResourceException;
import com.gym.sistema.Exception.ResourceNotFountException;
import com.gym.sistema.Repositorios.ClienteRepositorio;
import com.gym.sistema.Repositorios.EstadoCivilRepositorio;
import com.gym.sistema.Repositorios.GeneroRepositorio;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteServicio {
    private final ClienteRepositorio clienteRepositorio;
    private final EstadoCivilRepositorio estadoCivilRepositorio;
    private final GeneroRepositorio generoRepositorio;

    public Cliente addCliente(ClienteRequest request) {
        if (clienteRepositorio.findByCedula(request.getCedula()).isPresent()) {
            throw new DuplicateResourceException("Ya existe un cliente con esa cédula");
        }
        if (request.getCorreo() != null && clienteRepositorio.existsByCorreo(request.getCorreo())) {
            throw new DuplicateResourceException("Ya existe un cliente con ese correo");
        }

        Cliente cliente = new Cliente();
        cliente.setCedula(request.getCedula());
        cliente.setNombre(request.getNombre());
        cliente.setApellido(request.getApellido());
        cliente.setCorreo(request.getCorreo());
        cliente.setDireccion(request.getDireccion());
        cliente.setTelefono(request.getTelefono());
        cliente.setFechaNacimiento(request.getFechaNacimiento());
        cliente.setEstadoCivil(estadoCivilRepositorio.findById(request.getEstadoCivilId())
            .orElseThrow(() -> new ResourceNotFountException(
                "No se encontró el estado civil con id " + request.getEstadoCivilId())));
        cliente.setGenero(generoRepositorio.findById(request.getGeneroId())
            .orElseThrow(() -> new ResourceNotFountException(
                "No se encontró el género con id " + request.getGeneroId())));
        return clienteRepositorio.save(cliente);
    }

    @Transactional(readOnly = true)
    public List<Cliente> getAllClientes() {
        return clienteRepositorio.findAll();
    }

    @Transactional(readOnly = true)
    public Cliente getClienteById(Long id) {
        return clienteRepositorio.findById(id)
            .orElseThrow(() -> new ResourceNotFountException("No se encontró el cliente con id " + id));
    }

    @Transactional(readOnly = true)
    public Optional<Cliente> getClienteByCedula(String cedula) {
        return clienteRepositorio.findByCedula(cedula);
    }

    public void deleteCliente(Long id) {
        clienteRepositorio.delete(getClienteById(id));
    }
}
