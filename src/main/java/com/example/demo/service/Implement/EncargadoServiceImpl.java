package com.example.demo.service.Implement;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Encargado;
import com.example.demo.repository.EncargadoRepository;
import com.example.demo.service.Interface.IEncargadoService;

@Service 
public class EncargadoServiceImpl implements IEncargadoService{
    private final EncargadoRepository encargadoRepository;

    public EncargadoServiceImpl(EncargadoRepository encargadoRepository) {
        this.encargadoRepository = encargadoRepository;
    }

    @Override
    public boolean registrarEncargado(Encargado encargado) {
        encargadoRepository.save(encargado);
        return true;
    }
    
    @Override
    public Encargado buscarPorDocumento(String documento) {
        return encargadoRepository.findByDocumento(documento);
    }

    @Override
    public List<Encargado> listarEncargados() {
        return encargadoRepository.findAll();
    }

    @Override
    public boolean modificarEncargado(Encargado encargado) {
        encargadoRepository.save(encargado);
        return true;
    }
    
    @Override
    public Encargado obtenerEncargado(Integer id) {
        return encargadoRepository.findById(id).orElse(null);
    }

    @Override
    public boolean removerEncargado(Integer id) {
         encargadoRepository.deleteById(id);
        return true;
    }
}
