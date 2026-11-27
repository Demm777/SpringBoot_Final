package com.example.demo.service.Interface;

import java.util.List;

import com.example.demo.model.Ubicacion;

public interface IUbicacionService {
    boolean registrarUbicacion(Ubicacion ubicacion);
    Ubicacion obtenerUbicacion(Integer id);
    Ubicacion buscarPorCodigo(String codigo);
    List<Ubicacion> listarUbicaciones();
    List<Ubicacion> listarUbicacionesPorEncargado(Integer idEncargado);
    boolean modificarUbicacion(Ubicacion ubicacion);
    boolean removerUbicacion(Integer id);
}
