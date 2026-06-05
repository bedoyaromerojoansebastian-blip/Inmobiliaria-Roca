package com.inmuebles.inmobiliaria.repository;

import com.inmuebles.inmobiliaria.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    
    // Agregado para poder validar credenciales en el futuro
    Optional<Usuario> findByCorreo(String correo);
}