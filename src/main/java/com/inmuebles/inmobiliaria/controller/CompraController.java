package com.inmuebles.inmobiliaria.controller;

import com.inmuebles.inmobiliaria.entity.Compra;
import com.inmuebles.inmobiliaria.service.CompraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compras")
@CrossOrigin(origins = "*")
public class CompraController {

    @Autowired
    private CompraService compraService;

    @PostMapping
    public Compra guardar(@RequestBody Compra compra) {
        return compraService.guardar(compra);
    }

    @GetMapping
    public List<Compra> listar() {
        return compraService.listar();
    }

    @GetMapping("/{id}")
    public Compra buscarPorId(@PathVariable Integer id) {
        return compraService.buscarPorId(id);
    }

    // Nuevo: Endpoint para ver las compras de un cliente (Ej: /api/compras/cliente/5)
    @GetMapping("/cliente/{idCliente}")
    public List<Compra> listarPorCliente(@PathVariable Integer idCliente) {
        return compraService.buscarPorCliente(idCliente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        compraService.eliminar(id);
    }
}