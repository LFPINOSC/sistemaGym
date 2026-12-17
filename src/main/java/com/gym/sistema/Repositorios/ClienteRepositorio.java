package com.gym.sistema.Repositorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gym.sistema.Entidades.Cliente;

public interface ClienteRepositorio  extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByCedula(String cedula);
    List<Cliente> findByNombreContainingIgnoreCase(String nombre);
    boolean existsByCorreo(String correo);
    boolean existsByEstadoCivil_Id(Long estadoCivilId);
    boolean existsByGenero_Id(Long generoId);
}
