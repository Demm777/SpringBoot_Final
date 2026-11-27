package com.example.demo.service.Implement;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Licencia;
import com.example.demo.repository.LicenciaRepository;
import com.example.demo.service.Interface.ILicenciaService;

@Service 
public class LicenciaServiceImpl implements ILicenciaService{
    private final LicenciaRepository licenciaRepository;

    public LicenciaServiceImpl(LicenciaRepository licenciaRepository) {
        this.licenciaRepository = licenciaRepository;
    }

    @Override
    public boolean registrarLicencia(Licencia licencia) {
        licenciaRepository.save(licencia);
        return true;
    }
    
    @Override
    public Licencia buscarPorCodigo(String codigo) {
        return licenciaRepository.findByCodigo(codigo);
    }

    @Override
    public List<Licencia> listarLicencias() {
        return licenciaRepository.findAll();
    }

    @Override
    public boolean modificarLicencia(Licencia licencia) {
        licenciaRepository.save(licencia);
        return true;
    }
    
    @Override
    public Licencia obtenerLicencia(Integer id) {
        return licenciaRepository.findById(id).orElse(null);
    }

    @Override
    public boolean removerLicencia(Integer id) {
        licenciaRepository.deleteById(id);
        return true;
    }

    @Override
    public List<Licencia> listarEquiposPorLicencia(Integer idEquipo) {
        return licenciaRepository.findByEquipoIdEquipo (idEquipo);
    }

    @Override
    public List<Licencia> listarProveedoresPorLicencia(Integer idProveedor) {
        return licenciaRepository.findByProveedorIdProveedor(idProveedor);
    }
}
