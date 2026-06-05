package com.inmuebles.inmobiliaria.service;

import com.inmuebles.inmobiliaria.dto.PublicacionDTO;
import com.inmuebles.inmobiliaria.entity.*;
import com.inmuebles.inmobiliaria.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class PublicacionService {

    private final PublicacionRepository publicacionRepository;
    private final PropiedadRepository propiedadRepository;
    private final ImagenPropiedadRepository imagenRepository;
    private final UsuarioRepository usuarioRepository;

    public PublicacionService(PublicacionRepository publicacionRepository, 
                              PropiedadRepository propiedadRepository,
                              ImagenPropiedadRepository imagenRepository,
                              UsuarioRepository usuarioRepository) {
        this.publicacionRepository = publicacionRepository;
        this.propiedadRepository = propiedadRepository;
        this.imagenRepository = imagenRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public Publicacion guardarCompleta(PublicacionDTO dto) {
        Propiedad propiedad = new Propiedad();
        propiedad.setTitulo(dto.getTitulo());
        propiedad.setTipo(dto.getTipo());
        propiedad.setUbicacion(dto.getUbicacion());
        propiedad.setCiudad(dto.getCiudad());
        propiedad.setZona(dto.getZona() != null ? dto.getZona() : "General");
        propiedad.setPrecio(dto.getPrecio());
        propiedad.setHabitaciones(dto.getHabitaciones());
        propiedad.setBanos(dto.getBanos());
        propiedad.setParqueadero(dto.getParqueadero());
        propiedad.setGym(dto.getGym());
        propiedad.setDescripcion(dto.getDescripcion());
        propiedad = propiedadRepository.save(propiedad);

        Usuario usuario = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Publicacion pub = new Publicacion();
        pub.setPropiedad(propiedad);
        pub.setUsuario(usuario);
        pub.setDescripcion(dto.getDescripcion());
        pub.setTipoPublicacion(dto.getTipoPublicacion()); // Se guarda al crear
        pub.setEstado("Activo");
        pub.setFechaPublicacion(LocalDate.now());
        
        guardarImagenesBase64(propiedad, dto.getImagenes());
        return publicacionRepository.save(pub);
    }

    @Transactional
    public Publicacion actualizarPublicacion(Integer id, PublicacionDTO dto) {
        Publicacion pub = publicacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Publicación no encontrada"));

        Propiedad prop = pub.getPropiedad();
        prop.setTitulo(dto.getTitulo());
        prop.setTipo(dto.getTipo());
        prop.setPrecio(dto.getPrecio());
        prop.setCiudad(dto.getCiudad());
        prop.setUbicacion(dto.getUbicacion());
        prop.setZona(dto.getZona());
        prop.setDescripcion(dto.getDescripcion());
        prop.setHabitaciones(dto.getHabitaciones());
        prop.setBanos(dto.getBanos());
        prop.setParqueadero(dto.getParqueadero());
        prop.setGym(dto.getGym());
        propiedadRepository.save(prop);

        // --- ESTA ES LA BENDITA LÍNEA QUE LE FALTABA ---
        pub.setTipoPublicacion(dto.getTipoPublicacion()); 
        pub.setDescripcion(dto.getDescripcion());

        if (dto.getImagenes() != null && !dto.getImagenes().isEmpty()) {
            imagenRepository.deleteByPropiedad(prop);
            guardarImagenesBase64(prop, dto.getImagenes());
        }

        return publicacionRepository.save(pub);
    }

    private void guardarImagenesBase64(Propiedad propiedad, List<String> imagenes) {
        if (imagenes != null) {
            for (String base64 : imagenes) {
                ImagenPropiedad img = new ImagenPropiedad();
                img.setUrlImagen(base64);
                img.setPropiedad(propiedad);
                imagenRepository.save(img);
            }
        }
    }

    public List<Publicacion> listarActivas() { return publicacionRepository.findByEstado("Activo"); }
    public List<Publicacion> listarPorUsuario(Integer id) { return publicacionRepository.findByUsuario_IdUsuario(id); }
    public Publicacion buscarPorId(Integer id) { return publicacionRepository.findById(id).orElse(null); }
    
    @Transactional
    public void eliminar(Integer id) {
        Publicacion pub = publicacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Publicación no encontrada"));
        pub.setEstado("Inactivo");
        publicacionRepository.save(pub); }
}