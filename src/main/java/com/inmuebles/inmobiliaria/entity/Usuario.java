package com.inmuebles.inmobiliaria.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
@Table(name = "Usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Usuario")
    private Integer idUsuario;

    @Column(name = "Correo", nullable = false, unique = true, length = 100)
    private String correo;

    @Column(name = "Contrasena", nullable = false, length = 100)
    private String contrasena;

    @Enumerated(EnumType.STRING)
    @Column(name = "Tipo_usuario", nullable = false, length = 20)
    private TipoUsuario tipoUsuario;

    @JsonIgnore
    @OneToMany(mappedBy = "usuario")
    private List<Inmobiliaria> inmobiliarias;

    // Agregado: Relación con Propietario para que no se pierda la conexión
    @JsonIgnore
    @OneToMany(mappedBy = "usuario")
    private List<Propietario> propietarios;

    // Agregado: Relación con Cliente
    @JsonIgnore
    @OneToMany(mappedBy = "usuario")
    private List<Cliente> clientes;

    public enum TipoUsuario {
        Administrador, Cliente, Propietario, Inmobiliaria
    }

    public Usuario() {}

    // Getters y setters originales
    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
    public TipoUsuario getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(TipoUsuario tipoUsuario) { this.tipoUsuario = tipoUsuario; }

    public List<Inmobiliaria> getInmobiliarias() { return inmobiliarias; }
    public void setInmobiliarias(List<Inmobiliaria> inmobiliarias) { this.inmobiliarias = inmobiliarias; }

    // Nuevos getters y setters para mantener la integridad
    public List<Propietario> getPropietarios() { return propietarios; }
    public void setPropietarios(List<Propietario> propietarios) { this.propietarios = propietarios; }

    public List<Cliente> getClientes() { return clientes; }
    public void setClientes(List<Cliente> clientes) { this.clientes = clientes; }
}
