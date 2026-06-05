package com.inmuebles.inmobiliaria.controller;

import com.inmuebles.inmobiliaria.entity.*;
import com.inmuebles.inmobiliaria.service.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final ClienteService clienteService;
    private final PropietarioService propietarioService;
    private final InmobiliariaService inmobiliariaService;

    public UsuarioController(UsuarioService usuarioService, ClienteService clienteService, 
                             PropietarioService propietarioService, InmobiliariaService inmobiliariaService) {
        this.usuarioService = usuarioService;
        this.clienteService = clienteService;
        this.propietarioService = propietarioService;
        this.inmobiliariaService = inmobiliariaService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        Usuario usuario = usuarioService.autenticar(credenciales.get("correo"), credenciales.get("contrasena"));
        return usuario != null ? ResponseEntity.ok(usuario) : ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Error");
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody Map<String, String> datos) {
        // 1. Crear Usuario
        Usuario u = new Usuario();
        u.setCorreo(datos.get("correo"));
        u.setContrasena(datos.get("pass"));
        String tipo = datos.get("tipo").toUpperCase();
        u.setTipoUsuario(Usuario.TipoUsuario.valueOf(tipo.charAt(0) + tipo.substring(1).toLowerCase()));
        Usuario guardado = usuarioService.guardar(u);

        // 2. Crear Perfil vinculado
        if (tipo.equals("CLIENTE")) {
            Cliente c = new Cliente();
            c.setNombre(datos.get("nombre"));
            c.setCorreo(guardado.getCorreo());
            c.setTelefono("Sin definir");
            c.setUsuario(guardado);
            clienteService.guardar(c);
        } else if (tipo.equals("PROPIETARIO")) {
            Propietario p = new Propietario();
            p.setNombre(datos.get("nombre"));
            p.setCorreo(guardado.getCorreo());
            p.setTelefono("Sin definir");
            p.setUsuario(guardado);
            propietarioService.guardar(p);
        } else if (tipo.equals("INMOBILIARIA")) {
            Inmobiliaria i = new Inmobiliaria();
            i.setNombre(datos.get("nombre"));
            i.setDireccion("Sin definir");
            i.setTelefono("Sin definir");
            i.setUsuario(guardado);
            inmobiliariaService.guardar(i);
        }
        return ResponseEntity.ok(guardado);
    }

    @GetMapping
    public List<Usuario> listar() { return usuarioService.listar(); }
}