package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Proveedor;
import com.example.demo.service.Interface.IProveedorService;

@Controller
@RequestMapping ("/proveedores")
public class ProveedorController {
    private final IProveedorService proveedorService;

    public ProveedorController(IProveedorService proveedorService) {
        this.proveedorService = proveedorService;
    }
    
    @GetMapping
    public String verFormulario(Model model) {
        model.addAttribute("proveedor", new Proveedor());
        return  "proveedores";
    }

    @PostMapping
    public String procesarAccion(@RequestParam (required = false) String accion,
                                 @RequestParam (required = false) String nit,
                                 @ModelAttribute Proveedor proveedor,
                                 Model model) {
        String mensaje="";
        String tipoMensaje="exito";
        try {
            if ("crear".equals(accion)) {
                proveedorService.registrarProveedor(proveedor);
                mensaje="El Proveedor '"+proveedor.getRazonSocial()+"' ha sido registrado";
                model.addAttribute("proveedor", new Proveedor());
            }else if("modificar".equals(accion)){
                proveedorService.modificarProveedor(proveedor);
                mensaje="El Proveedor '"+proveedor.getRazonSocial()+"' ha sido modificado";
                model.addAttribute("proveedor", new Proveedor());
            }else if("eliminar".equals(accion)){
                proveedorService.removerProveedor(proveedor.getIdProveedor());
                mensaje="El Proveedor '"+proveedor.getRazonSocial()+"' ha sido eliminado";
                model.addAttribute("proveedor", new Proveedor());
            }else if("buscar".equals(accion)){
                Proveedor encontrado = proveedorService.buscarPorNit(nit);
                if(encontrado != null){
                    model.addAttribute("proveedor", encontrado);
                    mensaje="Proveedor encontrado";
                }else{
                    mensaje="No se encontró un proveedor con el nit: "+nit;
                    tipoMensaje="error";
                    model.addAttribute("proveedor", proveedor);
                }
            }else if("listar".equals(accion)){
                List<Proveedor> lista=proveedorService.listarProveedores();
                model.addAttribute("listaProveedores", lista);
                return "list/listaProveedores";
            }
        } catch (Exception e) {
            tipoMensaje="error";
            String errStr = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if(errStr.contains("duplicate")){
                if(errStr.contains("documento")){
                    mensaje="Error, ya existe un proveedor con el nit '"+proveedor.getNit()+"' ingresado";
                }
            }else{
                mensaje="Error, "+e.getMessage();
            }
            model.addAttribute("proveedor", proveedor);
        }
        model.addAttribute("mensaje",mensaje);
        model.addAttribute("tipoMensaje",tipoMensaje);
        return "proveedores";
    }
}
