package com.inmuebles.inmobiliaria.controller;

import com.inmuebles.inmobiliaria.entity.Cliente;
import com.inmuebles.inmobiliaria.service.ClienteService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public Cliente crear(@RequestBody Cliente cliente) {
        return clienteService.guardar(cliente);
    }

    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listar();
    }

    @GetMapping("/{id}")
    public Cliente obtener(@PathVariable Integer id) {
        return clienteService.buscarPorId(id);
    }

    @GetMapping("/usuario/{idUsuario}")
    public Cliente obtenerPorUsuario(@PathVariable Integer idUsuario) {
        return clienteService.buscarPorUsuario(idUsuario);
    }

    @PutMapping("/{id}")
    public Cliente actualizar(@PathVariable Integer id, @RequestBody Cliente cliente) {
        cliente.setIdCliente(id);
        return clienteService.guardar(cliente);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {
        clienteService.eliminar(id);
        return "Cliente eliminado correctamente";
    }
}