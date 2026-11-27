package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.Equipo;

// @Repository 
public interface EquipoRepository extends JpaRepository <Equipo,Integer>{
    Equipo findByCodigo(String codigo);
    List<Equipo> findByProveedorIdProveedor(Integer idProveedor);
    List<Equipo> findByTipo(String tipo);

    //buscar por ubicacion
    @Query("SELECT e FROM Equipo e WHERE e.ubicacion.idUbicacion = : idUbicacion")
    List<Equipo> findByUbicacionIdUbicacion(@Param("idUbicacion") int idUbicacion);

    //buscar por encargado
    @Query("SELECT e FROM Equipo e WHERE e.ubicacion.encargado.idEncargado = : idEncargado")
    List<Equipo> findByEncargadoId(@Param("idEncargado") int idEncargado);
}
