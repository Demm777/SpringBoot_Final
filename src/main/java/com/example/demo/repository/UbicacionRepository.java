package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Ubicacion;
import java.util.List;


public interface UbicacionRepository extends JpaRepository <Ubicacion, Integer>{
    Ubicacion findByCodigo(String codigo);
    List<Ubicacion> findByEncargadoIdEncargado(Integer idEncargado);
}
