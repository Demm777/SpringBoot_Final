package com.example.demo.service.Implement;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Parte;
import com.example.demo.repository.ParteRepository;
import com.example.demo.service.Interface.IParteService;

@Service 
public class ParteServiceImpl implements IParteService{
    private final ParteRepository parteRepository;

    public ParteServiceImpl(ParteRepository parteRepository) {
        this.parteRepository = parteRepository;
    }

    @Override
    public boolean registrarParte(Parte parte) {
        parteRepository.save(parte);
        return true;
    }
    
    @Override
    public Parte buscarPorCodigo(String codigo) {
        return parteRepository.findByCodigo(codigo);
    }

    @Override
    public List<Parte> listarPartes() {
        return parteRepository.findAll();
    }

    @Override
    public boolean modificarParte(Parte parte) {
        parteRepository.save(parte);
        return true;
    }
    
    @Override
    public Parte obtenerParte(Integer id) {
        return parteRepository.findById(id).orElse(null);
    }

    @Override
    public boolean removerParte(Integer id) {
        parteRepository.deleteById(id);
        return true;
    }

    @Override
    public List<Parte> listarEquiposPorParte(Integer idEquipo) {
        return parteRepository.findByEquipoIdEquipo (idEquipo);
    }

    @Override
    public List<Parte> listarProveedoresPorParte(Integer idProveedor) {
        return parteRepository.findByProveedorIdProveedor(idProveedor);
    }
}
