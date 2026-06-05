package com.inmuebles.inmobiliaria.controller;

import com.inmuebles.inmobiliaria.entity.ImagenPropiedad;
import com.inmuebles.inmobiliaria.service.ImagenPropiedadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/imagenes-propiedad")
@CrossOrigin(origins = "*")
public class ImagenPropiedadController {

    @Autowired
    private ImagenPropiedadService imagenPropiedadService;

    @PostMapping
    public ImagenPropiedad guardar(@RequestBody ImagenPropiedad imagen) {
        return imagenPropiedadService.guardar(imagen);
    }

    // Endpoint para obtener la galería de una propiedad: GET /api/imagenes-propiedad/propiedad/5
    @GetMapping("/propiedad/{idPropiedad}")
    public List<ImagenPropiedad> listarPorPropiedad(@PathVariable Integer idPropiedad) {
        return imagenPropiedadService.listarPorPropiedad(idPropiedad);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        imagenPropiedadService.eliminar(id);
    }
}