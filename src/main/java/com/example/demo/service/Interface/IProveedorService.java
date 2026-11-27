package com.example.demo.service.Interface;

import java.util.List;

import com.example.demo.model.Proveedor;

public interface IProveedorService {
    boolean registrarProveedor(Proveedor proveedor);
    Proveedor obtenerProveedor(Integer id);
    Proveedor buscarPorNit(String nit);
    List<Proveedor> listarProveedores();
    boolean modificarProveedor(Proveedor proveedor);
    boolean removerProveedor(Integer id);
}
