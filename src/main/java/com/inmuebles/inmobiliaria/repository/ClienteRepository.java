package com.inmuebles.inmobiliaria.repository;

import com.inmuebles.inmobiliaria.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    
    // Agregado: Para encontrar los datos del perfil del cliente al loguearse
    Optional<Cliente> findByUsuario_IdUsuario(Integer idUsuario);
}