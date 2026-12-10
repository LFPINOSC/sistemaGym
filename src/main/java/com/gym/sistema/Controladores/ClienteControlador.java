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

import com.gym.sistema.Entidades.Cliente;
import com.gym.sistema.Servicios.ClienteServicio;

@Component 
@RestController 
@RequestMapping ("api/cliente")

public class ClienteControlador {
    @Autowired 
    private ClienteServicio clienteServcio;
    
    
    @GetMapping 
    public ResponseEntity<List<Cliente>> getAllClientes(){
        List<Cliente> clientes = clienteServcio.getAllClientes();
        return ResponseEntity.ok(clientes);
    }

    @PostMapping 
    public ResponseEntity<Cliente> createCliente(@RequestBody Cliente cliente){
        System.out.println("Creando cliente: " + cliente.getNombre() + " " + cliente.getApellido() + ", Cédula: " + cliente.getCedula());
        Cliente nuevoCliente = clienteServcio.addCliente(cliente);
        return ResponseEntity.status(201).body(nuevoCliente);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCliente(@PathVariable Long id){
        clienteServcio.deleteCliente(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping ("/{id}")
    public ResponseEntity<Cliente> getClienteById(@PathVariable Long id){
        Cliente cliente = clienteServcio.getClienteById(id);
        if(cliente != null){
            return ResponseEntity.ok(cliente);
        }else{
            return ResponseEntity.notFound().build();
        }
    }
}
