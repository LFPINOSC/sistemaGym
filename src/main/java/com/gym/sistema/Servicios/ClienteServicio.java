package com.gym.sistema.Servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gym.sistema.Entidades.Cliente;
import com.gym.sistema.Repositorios.ClienteRepositorio;

@Service 
public class ClienteServicio {
    @Autowired 
    private ClienteRepositorio clienteRepositorio;

    public Cliente addCliente(Cliente cliente){
        System.out.println("Cliente agregado: " + cliente.getNombre() + " " + cliente.getApellido() + ", Cédula: " + cliente.getCedula());
        return clienteRepositorio.save(cliente);
    }
    public List<Cliente> getAllClientes(){
        return clienteRepositorio.findAll();
    }
    public Cliente getClienteById(Long id){
        return clienteRepositorio.findById(id).orElse(null);
    }
    public Optional<Cliente> getClienteByCedula(String cedula){
        return clienteRepositorio.findByCedula(cedula);
    }
    public void deleteCliente(Long id){
        clienteRepositorio.deleteById(id);
    }
}
