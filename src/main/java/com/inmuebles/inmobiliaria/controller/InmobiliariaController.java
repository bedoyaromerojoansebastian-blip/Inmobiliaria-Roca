package com.inmuebles.inmobiliaria.controller;

import com.inmuebles.inmobiliaria.entity.Inmobiliaria;
import com.inmuebles.inmobiliaria.service.InmobiliariaService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api/inmobiliarias")
@CrossOrigin(origins = "*")
public class InmobiliariaController {

    private final InmobiliariaService inmobiliariaService;

    // Constructor unificado
    public InmobiliariaController(InmobiliariaService inmobiliariaService) {
        this.inmobiliariaService = inmobiliariaService;
    }

    @PostMapping
    public ResponseEntity<Inmobiliaria> guardar(@RequestBody Inmobiliaria inmobiliaria) {
        if (inmobiliaria.getUsuario() == null || inmobiliaria.getUsuario().getIdUsuario() == null) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
        Inmobiliaria nuevaInmobiliaria = inmobiliariaService.guardar(inmobiliaria);
        return new ResponseEntity<>(nuevaInmobiliaria, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Inmobiliaria> listar() {
        return inmobiliariaService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inmobiliaria> buscarPorId(@PathVariable Integer id) {
        Inmobiliaria inmobiliaria = inmobiliariaService.buscarPorId(id);
        return inmobiliaria != null ? ResponseEntity.ok(inmobiliaria) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<Inmobiliaria> obtenerPorUsuario(@PathVariable Integer idUsuario) {
        Inmobiliaria inmobiliaria = inmobiliariaService.buscarPorUsuario(idUsuario);
        return inmobiliaria != null ? ResponseEntity.ok(inmobiliaria) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Inmobiliaria> actualizar(@PathVariable Integer id, @RequestBody Inmobiliaria detalles) {
        Inmobiliaria existente = inmobiliariaService.buscarPorId(id);
        if (existente == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        
        existente.setNombre(detalles.getNombre());
        existente.setDireccion(detalles.getDireccion());
        existente.setTelefono(detalles.getTelefono());
        return ResponseEntity.ok(inmobiliariaService.guardar(existente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (inmobiliariaService.buscarPorId(id) == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        inmobiliariaService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}