package com.inmuebles.inmobiliaria.controller;

import com.inmuebles.inmobiliaria.entity.Propietario;
import com.inmuebles.inmobiliaria.service.PropietarioService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/propietarios")
@CrossOrigin(origins = "*")
public class PropietarioController {

    private final PropietarioService propietarioService;

    // Usamos el constructor para la inyección (más limpio y seguro)
    public PropietarioController(PropietarioService propietarioService) {
        this.propietarioService = propietarioService;
    }

    @PostMapping
    public Propietario crear(@RequestBody Propietario propietario) {
        return propietarioService.guardar(propietario);
    }

    @GetMapping
    public List<Propietario> listar() {
        return propietarioService.listar();
    }

    @GetMapping("/{id}")
    public Propietario obtenerPorId(@PathVariable Integer id) {
        return propietarioService.buscarPorId(id);
    }

    // Fundamental: Permite cargar el perfil cuando el Propietario inicia sesión
    @GetMapping("/usuario/{idUsuario}")
    public Propietario obtenerPorUsuario(@PathVariable Integer idUsuario) {
        return propietarioService.buscarPorUsuario(idUsuario);
    }

    @PutMapping("/{id}")
    public Propietario actualizar(@PathVariable Integer id, @RequestBody Propietario propietario) {
        Propietario existente = propietarioService.buscarPorId(id);
        if (existente != null) {
            existente.setNombre(propietario.getNombre());
            existente.setTelefono(propietario.getTelefono());
            existente.setCorreo(propietario.getCorreo());
            
            if(propietario.getUsuario() != null) {
                existente.setUsuario(propietario.getUsuario());
            }
            return propietarioService.guardar(existente);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        propietarioService.eliminar(id);
    }
}