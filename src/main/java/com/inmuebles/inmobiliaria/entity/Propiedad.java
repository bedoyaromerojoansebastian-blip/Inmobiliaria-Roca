package com.inmuebles.inmobiliaria.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@Entity
@Table(name = "Propiedad")
public class Propiedad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Propiedad")
    private Integer id;

    @Column(name = "Titulo", nullable = false, length = 150)
    private String titulo;

    @Column(name = "Tipo", nullable = false, length = 45)
    private String tipo;

    @Column(name = "Ubicacion", nullable = false, length = 100)
    private String ubicacion;

    @Column(name = "Ciudad", nullable = false, length = 100)
    private String ciudad;

    @Column(name = "Zona", nullable = false, length = 50)
    private String zona;

    @Column(name = "Precio", nullable = false)
    private Double precio;

    @Column(name = "Habitaciones", nullable = false)
    private Integer habitaciones;

    @Column(name = "Banos")
    private Integer banos;

    @Column(name = "Parqueadero")
    private Boolean parqueadero;

    @Column(name = "Gym")
    private Boolean gym;

    // --- AQUÍ AÑADIMOS EL CAMPO DESCRIPCIÓN PARA QUE NO DE ERROR ---
    @Column(name = "Descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "ID_Propietario", nullable = true)
    @JsonIgnoreProperties("propiedades")
    private Propietario propietario;

    @ManyToOne
    @JoinColumn(name = "ID_Inmobiliaria", nullable = true)
    @JsonIgnoreProperties("propiedades")
    private Inmobiliaria inmobiliaria;

    @OneToMany(mappedBy = "propiedad", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("propiedad") 
    private List<ImagenPropiedad> imagenes;

    public Propiedad() {}

    public Propiedad(Integer id, String titulo, String tipo, String ubicacion, String ciudad, String zona, 
                     Double precio, Integer habitaciones, Integer banos, Boolean parqueadero, 
                     Boolean gym, Propietario propietario, Inmobiliaria inmobiliaria, String descripcion) {
        this.id = id;
        this.titulo = titulo;
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.ciudad = ciudad;
        this.zona = zona;
        this.precio = precio;
        this.habitaciones = habitaciones;
        this.banos = banos;
        this.parqueadero = parqueadero;
        this.gym = gym;
        this.propietario = propietario;
        this.inmobiliaria = inmobiliaria;
        this.descripcion = descripcion;
    }

    // Getters y Setters existentes...
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getZona() { return zona; }
    public void setZona(String zona) { this.zona = zona; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public Integer getHabitaciones() { return habitaciones; }
    public void setHabitaciones(Integer habitaciones) { this.habitaciones = habitaciones; }
    public Integer getBanos() { return banos; }
    public void setBanos(Integer banos) { this.banos = banos; }
    public Boolean getParqueadero() { return parqueadero; }
    public void setParqueadero(Boolean parqueadero) { this.parqueadero = parqueadero; }
    public Boolean getGym() { return gym; }
    public void setGym(Boolean gym) { this.gym = gym; }
    public Propietario getPropietario() { return propietario; }
    public void setPropietario(Propietario propietario) { this.propietario = propietario; }
    public Inmobiliaria getInmobiliaria() { return inmobiliaria; }
    public void setInmobiliaria(Inmobiliaria inmobiliaria) { this.inmobiliaria = inmobiliaria; }
    public List<ImagenPropiedad> getImagenes() { return imagenes; }
    public void setImagenes(List<ImagenPropiedad> imagenes) { this.imagenes = imagenes; }

    // --- GETTER Y SETTER REAL DE DESCRIPCIÓN (REEMPLAZA LOS VACÍOS) ---
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}