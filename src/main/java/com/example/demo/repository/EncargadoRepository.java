package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Encargado;

public interface EncargadoRepository extends JpaRepository <Encargado, Integer>{
    Encargado findByDocumento(String documento);
}
