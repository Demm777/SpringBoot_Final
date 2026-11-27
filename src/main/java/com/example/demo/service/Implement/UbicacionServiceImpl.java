package com.example.demo.service.Implement;

import java.util.List;

import org.springframework.stereotype.Service;
import com.example.demo.model.Ubicacion;
import com.example.demo.repository.UbicacionRepository;
import com.example.demo.service.Interface.IUbicacionService;

@Service 
public class UbicacionServiceImpl implements IUbicacionService {

    private final UbicacionRepository ubicacionRepository;

    public UbicacionServiceImpl(UbicacionRepository ubicacionRepository) {
        this.ubicacionRepository = ubicacionRepository;
    }

    @Override
    public boolean registrarUbicacion(Ubicacion ubicacion) {
        ubicacionRepository.save(ubicacion);
        return true;
    }

    @Override
    public Ubicacion obtenerUbicacion(Integer id) {
        return ubicacionRepository.findById(id).orElse(null);
    }

    @Override
    public Ubicacion buscarPorCodigo(String codigo) {
        return ubicacionRepository.findByCodigo(codigo);
    }

    @Override
    public List<Ubicacion> listarUbicaciones() {
        return ubicacionRepository.findAll();
    }

    @Override
    public List<Ubicacion> listarUbicacionesPorEncargado(Integer idEncargado) {
        return ubicacionRepository.findByEncargadoIdEncargado(idEncargado);
    }

    @Override
    public boolean modificarUbicacion(Ubicacion ubicacion) {
        ubicacionRepository.save(ubicacion);
        return true;
    }

    @Override
    public boolean removerUbicacion(Integer id) {
        ubicacionRepository.deleteById(id);
        return true;
    }
}