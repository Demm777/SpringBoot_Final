package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author marin
 */
@Entity
@Table(name="encargados")
public class Encargado implements Serializable{
    //atributo de control
    private static final long serialVersionUID =1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_encargado")
    private Integer idEncargado;
    
    @Column(nullable=false, unique=true, length=15)
    private String documento;
    
    @Column(nullable=false, length=50)
    private String nombres;
    
    @Column(nullable=false, length=50)
    private String apellidos;
    
    @Column(nullable=false, length=10)
    private String celular;
    
    @Column(nullable=false, unique=true, length=50)
    private String correo;
    
    //relacion con ubicacion
    @OneToMany(mappedBy="encargado")
    private List<Ubicacion> ubicaciones = new ArrayList<>();

    public Encargado() {
    }

    public Encargado(Integer idEncargado, String documento, String nombres, String apellidos, String celular, String correo) {
        this.idEncargado = idEncargado;
        this.documento = documento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.celular = celular;
        this.correo = correo;
    }

    public Encargado(String documento, String nombres, String apellidos, String celular, String correo) {
        this.documento = documento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.celular = celular;
        this.correo = correo;
    }

    public Integer getIdEncargado() {
        return idEncargado;
    }

    public void setIdEncargado(Integer idEncargado) {
        this.idEncargado = idEncargado;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public List<Ubicacion> getUbicaciones() {
        return ubicaciones;
    }

    public void setUbicaciones(List<Ubicacion> ubicaciones) {
        this.ubicaciones = ubicaciones;
    }
    
    
}
