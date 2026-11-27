package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Licencia;

public interface LicenciaRepository extends JpaRepository <Licencia, Integer>{

    Licencia findByCodigo(String codigo);

    List<Licencia> findByEquipoIdEquipo(Integer idEquipo);
    
    List<Licencia> findByProveedorIdProveedor(Integer idProveedor);
}
