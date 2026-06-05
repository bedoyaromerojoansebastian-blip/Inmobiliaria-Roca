package com.inmuebles.inmobiliaria.dto;

import java.util.List;

public class PublicacionDTO {
    private String titulo;
    private String tipo;
    private String tipoPublicacion;
    private String ubicacion; 
    private String ciudad;
    private String zona;
    private Double precio;
    private String descripcion;
    private Integer habitaciones;
    private Integer banos;
    private Boolean parqueadero;
    private Boolean gym;
    private Integer idUsuario;
    private List<String> imagenes; 

    // --- GETTERS Y SETTERS ---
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

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Integer getHabitaciones() { return habitaciones; }
    public void setHabitaciones(Integer habitaciones) { this.habitaciones = habitaciones; }

    public Integer getBanos() { return banos; }
    public void setBanos(Integer banos) { this.banos = banos; }

    public Boolean getParqueadero() { return parqueadero; }
    public void setParqueadero(Boolean parqueadero) { this.parqueadero = parqueadero; }

    public Boolean getGym() { return gym; }
    public void setGym(Boolean gym) { this.gym = gym; }

    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

    public List<String> getImagenes() { return imagenes; }
    public void setImagenes(List<String> imagenes) { this.imagenes = imagenes; }
    
    public String getTipoPublicacion() { return tipoPublicacion; }
    public void setTipoPublicacion(String tipoPublicacion) { this.tipoPublicacion = tipoPublicacion; }
}