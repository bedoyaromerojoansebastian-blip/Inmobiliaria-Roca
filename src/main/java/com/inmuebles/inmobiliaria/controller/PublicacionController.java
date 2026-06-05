package com.inmuebles.inmobiliaria.controller;

import com.inmuebles.inmobiliaria.dto.PublicacionDTO;
import com.inmuebles.inmobiliaria.entity.Publicacion;
import com.inmuebles.inmobiliaria.service.PublicacionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/publicaciones")
@CrossOrigin(origins = "*")
public class PublicacionController {

    private final PublicacionService publicacionService;

    public PublicacionController(PublicacionService publicacionService) {
        this.publicacionService = publicacionService;
    }

    @PostMapping("/crear-completa")
    public Publicacion crearCompleta(@RequestBody PublicacionDTO dto) {
        return publicacionService.guardarCompleta(dto);
    }

    @GetMapping("/activas")
    public List<Publicacion> listarActivas() {
        return publicacionService.listarActivas();
    }

    @GetMapping("/usuario/{idUsuario}")
    public List<Publicacion> listarPorUsuario(@PathVariable Integer idUsuario) {
        return publicacionService.listarPorUsuario(idUsuario);
    }

    @GetMapping("/{id}")
    public Publicacion obtenerPorId(@PathVariable Integer id) {
        return publicacionService.buscarPorId(id);
    }

    // --- ESTE ES EL MÉTODO QUE FALTABA PARA QUE FUNCIONE EL FORMULARIO DE EDICIÓN ---
    @PutMapping("/actualizar/{id}")
    public Publicacion actualizar(@PathVariable Integer id, @RequestBody PublicacionDTO dto) {
        return publicacionService.actualizarPublicacion(id, dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        publicacionService.eliminar(id);
    }
}