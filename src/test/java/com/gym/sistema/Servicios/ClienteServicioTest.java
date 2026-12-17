package com.gym.sistema.Servicios;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;

import com.gym.sistema.DTO.ClienteRequest;
import com.gym.sistema.Entidades.Cliente;
import com.gym.sistema.Entidades.EstadoCivil;
import com.gym.sistema.Entidades.Genero;
import com.gym.sistema.Exception.ResourceNotFountException;
import com.gym.sistema.Repositorios.ClienteRepositorio;
import com.gym.sistema.Repositorios.EstadoCivilRepositorio;
import com.gym.sistema.Repositorios.GeneroRepositorio;

class ClienteServicioTest {
    private final ClienteRepositorio clienteRepositorio = mock(ClienteRepositorio.class);
    private final EstadoCivilRepositorio estadoCivilRepositorio = mock(EstadoCivilRepositorio.class);
    private final GeneroRepositorio generoRepositorio = mock(GeneroRepositorio.class);
    private final ClienteServicio clienteServicio =
        new ClienteServicio(clienteRepositorio, estadoCivilRepositorio, generoRepositorio);

    @Test
    void addClienteResolvesCatalogRelationsById() {
        ClienteRequest request = request();
        EstadoCivil estadoCivil = new EstadoCivil();
        estadoCivil.setId(1L);
        Genero genero = new Genero();
        genero.setId(2L);

        when(clienteRepositorio.findByCedula(request.getCedula())).thenReturn(Optional.empty());
        when(estadoCivilRepositorio.findById(1L)).thenReturn(Optional.of(estadoCivil));
        when(generoRepositorio.findById(2L)).thenReturn(Optional.of(genero));
        when(clienteRepositorio.save(any(Cliente.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Cliente created = clienteServicio.addCliente(request);

        assertSame(estadoCivil, created.getEstadoCivil());
        assertSame(genero, created.getGenero());
    }

    @Test
    void addClienteRejectsUnknownEstadoCivil() {
        ClienteRequest request = request();
        when(clienteRepositorio.findByCedula(request.getCedula())).thenReturn(Optional.empty());
        when(estadoCivilRepositorio.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFountException.class, () -> clienteServicio.addCliente(request));
        verify(clienteRepositorio, never()).save(any(Cliente.class));
    }

    private ClienteRequest request() {
        ClienteRequest request = new ClienteRequest();
        request.setCedula("0123456789");
        request.setNombre("Maria");
        request.setApellido("Lopez");
        request.setEstadoCivilId(1L);
        request.setGeneroId(2L);
        return request;
    }
}
