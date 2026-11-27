package com.example.demo.service.Implement;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Equipo;
import com.example.demo.repository.EquipoRepository;
import com.example.demo.service.Interface.IEquipoService;

@Service 
public class EquipoServiceImpl implements IEquipoService{
    private final EquipoRepository equipoRepository;

    public EquipoServiceImpl(EquipoRepository equipoRepository) {
        this.equipoRepository = equipoRepository;
    }

    @Override
    public boolean registrarEquipo(Equipo equipo) {
        equipoRepository.save(equipo);
        return true;
    }
    
    @Override
    public Equipo buscarPorCodigo(String codigo) {
        return equipoRepository.findByCodigo(codigo);
    }

    @Override
    public List<Equipo> listarEquipos() {
        return equipoRepository.findAll();
    }

    @Override
    public boolean modificarEquipo(Equipo equipo) {
        equipoRepository.save(equipo);
        return true;
    }
    
    @Override
    public Equipo obtenerEquipo(Integer id) {
        return equipoRepository.findById(id).orElse(null);
    }

    @Override
    public boolean removerEquipo(Integer id) {
         equipoRepository.deleteById(id);
        return true;
    }

    @Override
    public List<Equipo> listarUbicacionesPorEquipo(Integer idUbicacion) {
        return equipoRepository.findByUbicacionIdUbicacion(idUbicacion);
    }

    @Override
    public List<Equipo> listarProveedoresPorEquipo(Integer idProveedor) {
        return equipoRepository.findByProveedorIdProveedor(idProveedor);
    }

    @Override
    public List<Equipo> listarEncargadosPorEquipo(Integer idEncargado) {
        return equipoRepository.findByEncargadoId(idEncargado);
    }

    @Override 
    public List<Equipo> listarEquiposPorTipo(String tipo){
        return equipoRepository.findByTipo(tipo);
    }

    @Override
    public long contarTotalEquipos() {
        return equipoRepository.count();
    }

}
