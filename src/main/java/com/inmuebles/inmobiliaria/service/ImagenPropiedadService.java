package com.inmuebles.inmobiliaria.service;

import com.inmuebles.inmobiliaria.entity.ImagenPropiedad;
import com.inmuebles.inmobiliaria.repository.ImagenPropiedadRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ImagenPropiedadService {

    private final ImagenPropiedadRepository imagenPropiedadRepository;

    public ImagenPropiedadService(ImagenPropiedadRepository imagenPropiedadRepository) {
        this.imagenPropiedadRepository = imagenPropiedadRepository;
    }

    public ImagenPropiedad guardar(ImagenPropiedad imagen) {
        return imagenPropiedadRepository.save(imagen);
    }

    public List<ImagenPropiedad> listarPorPropiedad(Integer idPropiedad) {
        // Usamos el nuevo método del repositorio que no falla
        return imagenPropiedadRepository.findByPropiedad_Id(idPropiedad);
    }

    public void eliminar(Integer id) {
        imagenPropiedadRepository.deleteById(id);
    }
}