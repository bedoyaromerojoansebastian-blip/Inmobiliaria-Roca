package com.inmuebles.inmobiliaria.repository;

import com.inmuebles.inmobiliaria.entity.Publicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PublicacionRepository extends JpaRepository<Publicacion, Integer> {
    
    List<Publicacion> findByEstado(String estado);

    // Debe coincidir exactamente con el campo 'idUsuario' de tu entidad Usuario
    List<Publicacion> findByUsuario_IdUsuario(Integer idUsuario);
}