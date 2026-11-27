package com.example.demo.service.Interface;

import java.util.List;

import com.example.demo.model.Encargado;

public interface IEncargadoService {
    boolean registrarEncargado(Encargado encargado);
    Encargado obtenerEncargado(Integer id);
    Encargado buscarPorDocumento(String documento);
    List<Encargado> listarEncargados();
    boolean modificarEncargado(Encargado encargado);
    boolean removerEncargado(Integer id);
}
