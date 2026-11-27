package com.example.demo.service.Interface;

import java.util.List;

import com.example.demo.model.Licencia;

public interface ILicenciaService {
    boolean registrarLicencia(Licencia licencia);
    Licencia obtenerLicencia(Integer id);
    Licencia buscarPorCodigo(String codigo);
    List<Licencia> listarLicencias();
    List<Licencia> listarEquiposPorLicencia(Integer idEquipo);
    List<Licencia> listarProveedoresPorLicencia(Integer idProveedor);
    boolean modificarLicencia(Licencia licencia);
    boolean removerLicencia(Integer id);
}
