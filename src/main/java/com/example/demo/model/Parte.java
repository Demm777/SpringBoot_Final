package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

/**
 *
 * @author marin
 */
@Entity
@Table(name="Partes")
public class Parte implements Serializable{
    //atributo de control
    private static final long serialVersionUID =1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_parte")
    private Integer idParte;
    
    @Column(nullable=false, unique=true, length=10)
    private String codigo;
    
    @Column(nullable=false, length=50)
    private String nombre;
    
    @Column(nullable=false, length=50)
    private String marca;
    
    @Column(nullable=false)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date fechaCompra;
    
    @Column(nullable=false)
    private String garantia;
    
    //llabe forania para la relasion con equipo
    @ManyToOne
    @JoinColumn(name="id_equipo",nullable=false)
    private Equipo equipo;
    
    //llabe forania para la relasion con proveedor
    @ManyToOne
    @JoinColumn(name="id_proveedor",nullable=false)
    private Proveedor proveedor;

    public Parte() {
    }

    public Parte(Integer idParte, String codigo, String nombre, String marca, Date fechaCompra, String garantia, Equipo equipo, Proveedor proveedor) {
        this.idParte = idParte;
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.fechaCompra = fechaCompra;
        this.garantia = garantia;
        this.equipo = equipo;
        this.proveedor = proveedor;
    }

    public Parte(String codigo, String nombre, String marca, Date fechaCompra, String garantia, Equipo equipo, Proveedor proveedor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.fechaCompra = fechaCompra;
        this.garantia = garantia;
        this.equipo = equipo;
        this.proveedor = proveedor;
    }
    
    public Integer getIdParte() {
        return idParte;
    }

    public void setIdParte(Integer idParte) {
        this.idParte = idParte;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Date getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(Date fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public String getGarantia() {
        return garantia;
    }

    public void setGarantia(String garantia) {
        this.garantia = garantia;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }
    
    
}
