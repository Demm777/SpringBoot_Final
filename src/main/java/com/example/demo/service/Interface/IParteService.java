package com.example.demo.service.Interface;

import java.util.List;

import com.example.demo.model.Parte;

public interface IParteService {
    boolean registrarParte(Parte parte);
    Parte obtenerParte(Integer id);
    Parte buscarPorCodigo(String codigo);
    List<Parte> listarPartes();
    List<Parte> listarEquiposPorParte(Integer idEquipo);
    List<Parte> listarProveedoresPorParte(Integer idProveedor);
    boolean modificarParte(Parte parte);
    boolean removerParte(Integer id);
}
