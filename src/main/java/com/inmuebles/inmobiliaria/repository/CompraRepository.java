package com.inmuebles.inmobiliaria.repository;

import com.inmuebles.inmobiliaria.entity.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CompraRepository extends JpaRepository<Compra, Integer> {
    
    // Para ver todas las compras realizadas por un cliente específico
    List<Compra> findByCliente_IdCliente(Integer idCliente);

    // Para verificar si una propiedad específica ya tiene un registro de compra
    List<Compra> findByPropiedad_Id(Integer idPropiedad);
}