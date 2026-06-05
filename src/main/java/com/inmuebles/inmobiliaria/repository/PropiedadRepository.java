package com.inmuebles.inmobiliaria.repository;

import com.inmuebles.inmobiliaria.entity.Propiedad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PropiedadRepository extends JpaRepository<Propiedad, Integer> {
    
    List<Propiedad> findByCiudad(String ciudad);
    List<Propiedad> findByTipo(String tipo);
    List<Propiedad> findByZona(String zona);
}