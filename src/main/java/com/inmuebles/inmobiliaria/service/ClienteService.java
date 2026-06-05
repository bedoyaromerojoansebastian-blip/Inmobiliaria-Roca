package com.inmuebles.inmobiliaria.service;

import com.inmuebles.inmobiliaria.entity.Cliente;
import com.inmuebles.inmobiliaria.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Integer id) {
        return clienteRepository.findById(id).orElse(null);
    }

    // Nuevo: Útil para cargar el perfil del cliente tras el login
    public Cliente buscarPorUsuario(Integer idUsuario) {
        return clienteRepository.findByUsuario_IdUsuario(idUsuario).orElse(null);
    }

    public void eliminar(Integer id) {
        clienteRepository.deleteById(id);
    }
}