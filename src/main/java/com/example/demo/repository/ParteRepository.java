package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Parte;

public interface ParteRepository extends JpaRepository <Parte, Integer> {

    Parte findByCodigo(String codigo);

    List<Parte> findByEquipoIdEquipo(Integer idEquipo);

    List<Parte> findByProveedorIdProveedor(Integer idProveedor);

}
