package com.inmuebles.inmobiliaria.repository;

import com.inmuebles.inmobiliaria.entity.Inmobiliaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface InmobiliariaRepository extends JpaRepository<Inmobiliaria, Integer> {
    
    // Agregado: Fundamental para vincular la cuenta de usuario con el perfil de la empresa
    Optional<Inmobiliaria> findByUsuario_IdUsuario(Integer idUsuario);
}