package com.inmuebles.inmobiliaria.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "Imagen_Propiedad")
public class ImagenPropiedad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Imagen")
    private Integer idImagen;

    @Lob
    @Column(name = "URL_Imagen", nullable = false, columnDefinition = "LONGTEXT")
    private String urlImagen;

    @ManyToOne
    @JoinColumn(name = "ID_Propiedad", nullable = false)
    @JsonIgnoreProperties("imagenes") // ESTO CORTA EL REGRESO HACIA PROPIEDAD
    private Propiedad propiedad;

    public ImagenPropiedad() {}

    public Integer getIdImagen() { return idImagen; }
    public void setIdImagen(Integer idImagen) { this.idImagen = idImagen; }
    public String getUrlImagen() { return urlImagen; }
    public void setUrlImagen(String urlImagen) { this.urlImagen = urlImagen; }
    public Propiedad getPropiedad() { return propiedad; }
    public void setPropiedad(Propiedad propiedad) { this.propiedad = propiedad; }
}