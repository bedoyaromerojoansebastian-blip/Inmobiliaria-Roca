package com.inmuebles.inmobiliaria.repository;

import com.inmuebles.inmobiliaria.entity.Propietario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PropietarioRepository extends JpaRepository<Propietario, Integer> {
    
    // Permite obtener los datos personales del propietario mediante su ID de Usuario
    Optional<Propietario> findByUsuario_IdUsuario(Integer idUsuario);
}