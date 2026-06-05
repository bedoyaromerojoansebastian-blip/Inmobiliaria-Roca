package com.inmuebles.inmobiliaria.repository;

import com.inmuebles.inmobiliaria.entity.HistorialPublicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HistorialPublicacionRepository extends JpaRepository<HistorialPublicacion, Integer> {
    
    // Obtener historial de un cliente específico ordenado por fecha
    List<HistorialPublicacion> findByCliente_IdClienteOrderByFechaInteraccionDesc(Integer idCliente);
}