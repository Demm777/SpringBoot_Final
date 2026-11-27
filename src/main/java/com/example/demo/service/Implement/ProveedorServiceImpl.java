package com.example.demo.service.Implement;

import org.springframework.stereotype.Service;

import com.example.demo.model.Proveedor;
import com.example.demo.repository.ProveedorRepository;
import com.example.demo.service.Interface.IProveedorService;

@Service
public class ProveedorServiceImpl implements IProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorServiceImpl(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    @Override
    public boolean registrarProveedor(Proveedor proveedor) {
        proveedorRepository.save(proveedor);
        return true;
    }

    @Override
    public Proveedor obtenerProveedor(Integer id) {
        return proveedorRepository.findById(id).orElse(null);
    }

    @Override
    public Proveedor buscarPorNit(String nit) {
        return proveedorRepository.findByNit(nit);
    }

    @Override
    public boolean modificarProveedor(Proveedor proveedor) {
        proveedorRepository.save(proveedor);
        return true;
    }

    @Override
    public java.util.List<Proveedor> listarProveedores() {
        return proveedorRepository.findAll();
    }

    @Override
    public boolean removerProveedor(Integer id) {
        proveedorRepository.deleteById(id);
        return true;
    }
}