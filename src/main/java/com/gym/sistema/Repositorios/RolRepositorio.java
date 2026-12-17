package com.gym.sistema.Repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gym.sistema.Entidades.NombreRol;
import com.gym.sistema.Entidades.Rol;

public interface RolRepositorio extends  JpaRepository<Rol,Long>{
    Optional<Rol> findByNombre(NombreRol nombre);
}
