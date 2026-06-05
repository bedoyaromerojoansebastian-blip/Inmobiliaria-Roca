package com.inmuebles.inmobiliaria.service;

import com.inmuebles.inmobiliaria.entity.Usuario;
import com.inmuebles.inmobiliaria.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // Usado por el Registro
    public Usuario guardar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    // Usado por el Login
    public Usuario autenticar(String correo, String contrasena) {
        return usuarioRepository.findByCorreo(correo)
                .filter(u -> u.getContrasena().equals(contrasena))
                .orElse(null);
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Integer id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public Usuario buscarPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo).orElse(null);
    }

    public void eliminar(Integer id) {
        usuarioRepository.deleteById(id);
    }
}