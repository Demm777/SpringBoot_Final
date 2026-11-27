package com.example.demo.service.Interface;

import java.util.List;

import com.example.demo.model.Equipo;

public interface IEquipoService {
    boolean registrarEquipo(Equipo equipo);
    Equipo obtenerEquipo(Integer id);
    Equipo buscarPorCodigo(String codigo);
    List<Equipo> listarEquipos();
    List<Equipo> listarUbicacionesPorEquipo(Integer idUbicacion);
    List<Equipo> listarProveedoresPorEquipo(Integer idEProveedor);
    List<Equipo> listarEncargadosPorEquipo(Integer idEncargado);
    List<Equipo> listarEquiposPorTipo(String tipo);
    long contarTotalEquipos();
    boolean modificarEquipo(Equipo equipo);
    boolean removerEquipo(Integer id);
}
    