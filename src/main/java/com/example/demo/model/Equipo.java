package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

/**
 *
 * @author marin
 */
@Entity
@Table(name="equipos")
public class Equipo implements Serializable{
    //atributo de control
    private static final long serialVersionUID =1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_equipo")
    private Integer idEquipo;
    
    @Column(nullable=false, unique=true, length=10)
    private String codigo;
    
    @Column(nullable=false, length=25)
    private String marca;
    
    @Column(nullable=false, length=25)
    private String modelo;
   
    @Column(nullable=false, length=25)
    private String tipo;
    
    @Column(nullable=false)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date fechaCompra;
    
    //llabe forania para la relasion con Ubicacion
    @ManyToOne
    @JoinColumn(name="id_ubicacion",nullable=false)
    private Ubicacion ubicacion;
    
    //llabe forania para la relasion con proveedor
    @ManyToOne
    @JoinColumn(name="id_proveedor",nullable=false)
    private Proveedor proveedor;
    
    //relacion con parte
    @OneToMany(mappedBy="equipo")
    private List<Parte> partes= new ArrayList<>();    
    //relacion con licensia

    @OneToMany(mappedBy="equipo")
    private List<Licencia> licencias= new ArrayList<>();

    public Equipo() {
    }  

    public Equipo(Integer idEquipo, String codigo, String marca, String modelo, String tipo, Date fechaCompra, Ubicacion ubicacion, Proveedor proveedor) {
        this.idEquipo = idEquipo;
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.fechaCompra = fechaCompra;
        this.ubicacion = ubicacion;
        this.proveedor = proveedor;
    }

    public Equipo(String codigo, String marca, String modelo, String tipo, Date fechaCompra, Ubicacion ubicacion, Proveedor proveedor) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.fechaCompra = fechaCompra;
        this.ubicacion = ubicacion;
        this.proveedor = proveedor;
    }

    public Integer getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(Integer idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Date getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(Date fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public List<Parte> getPartes() {
        return partes;
    }

    public void setPartes(List<Parte> partes) {
        this.partes = partes;
    }

    public List<Licencia> getLicencias() {
        return licencias;
    }

    public void setLicencias(List<Licencia> licencias) {
        this.licencias = licencias;
    }
}
