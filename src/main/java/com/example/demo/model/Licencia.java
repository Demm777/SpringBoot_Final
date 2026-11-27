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
@Table(name="Licencias")
public class Licencia implements Serializable{
    //atributo de control
    private static final long serialVersionUID =1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_licencia")
    private Integer idLicencia;
    
    @Column(nullable=false, unique=true, length=10)
    private String codigo;
    
    @Column(nullable=false, length=50)
    private String nombre;
    
    @Column(nullable=false, unique=true, length=50)
    private String llave;
    
    @Column(nullable=false)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date fechaCompra;
    
    @Column(nullable=true)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date fechaVencimiento;
    
    //llabe forania para la relasion con equipo
    @ManyToOne
    @JoinColumn(name="id_equipo",nullable=false)
    private Equipo equipo;
    
    //llabe forania para la relasion con proveedor
    @ManyToOne
    @JoinColumn(name="id_proveedor",nullable=false)
    private Proveedor proveedor;

    public Licencia() {
    }

    public Licencia(Integer idLicencia, String codigo, String nombre, String llave, Date fechaCompra, Date fechaVencimiento, Equipo equipo, Proveedor proveedor) {
        this.idLicencia = idLicencia;
        this.codigo = codigo;
        this.nombre = nombre;
        this.llave = llave;
        this.fechaCompra = fechaCompra;
        this.fechaVencimiento = fechaVencimiento;
        this.equipo = equipo;
        this.proveedor = proveedor;
    }

    public Licencia(String codigo, String nombre, String llave, Date fechaCompra, Date fechaVencimiento, Equipo equipo, Proveedor proveedor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.llave = llave;
        this.fechaCompra = fechaCompra;
        this.fechaVencimiento = fechaVencimiento;
        this.equipo = equipo;
        this.proveedor = proveedor;
    }

    public Integer getIdLicencia() {
        return idLicencia;
    }

    public void setIdLicencia(Integer idLicencia) {
        this.idLicencia = idLicencia;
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

    public String getLlave() {
        return llave;
    }

    public void setLlave(String llave) {
        this.llave = llave;
    }

    public Date getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(Date fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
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
