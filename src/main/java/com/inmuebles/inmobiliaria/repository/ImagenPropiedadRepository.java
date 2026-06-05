package com.inmuebles.inmobiliaria.repository;

import com.inmuebles.inmobiliaria.entity.ImagenPropiedad;
import com.inmuebles.inmobiliaria.entity.Propiedad;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ImagenPropiedadRepository extends JpaRepository<ImagenPropiedad, Integer> {
    
    List<ImagenPropiedad> findByPropiedad_Id(Integer id);

	void deleteByPropiedad(Propiedad propiedad);
}