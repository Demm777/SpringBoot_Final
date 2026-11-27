package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Equipo;
import com.example.demo.service.Interface.IEquipoService;
import com.example.demo.service.Interface.IProveedorService;
import com.example.demo.service.Interface.IUbicacionService;

@Controller 
@RequestMapping ("/equipos")
public class EquipoController {
    private final IEquipoService equipoService;
    private final IUbicacionService ubicacionService;
    private final IProveedorService proveedorService;

    public EquipoController(IEquipoService equipoService, IUbicacionService ubicacionService, IProveedorService proveedorService) {
        this.equipoService = equipoService;
        this.ubicacionService = ubicacionService;
        this.proveedorService = proveedorService;
    }

    @GetMapping
    public String verFormulario(Model model) {
        model.addAttribute("equipo", new Equipo());
        model.addAttribute("listaUbicaciones", ubicacionService.listarUbicaciones());
        model.addAttribute("listaProveedores", proveedorService.listarProveedores());
        return  "equipos";
    }

    @PostMapping
    public String procesarAccion(@RequestParam (required = false) String accion,
                                 @RequestParam (required = false) String codigo,
                                 @ModelAttribute Equipo equipo,
                                 Model model) {
        String mensaje="";
        String tipoMensaje="exito";
        try {
            if ("crear".equals(accion)) {
                equipoService.registrarEquipo(equipo);
                mensaje="El Equipo '"+equipo.getMarca()+"' ha sido registrado";
                model.addAttribute("equipo", new Equipo());
            }else if("modificar".equals(accion)){
                equipoService.modificarEquipo(equipo);
                mensaje="El Equipo '"+equipo.getMarca()+"' ha sido modificado";
                model.addAttribute("equipo", new Equipo());
            }else if("eliminar".equals(accion)){
                equipoService.removerEquipo(equipo.getIdEquipo());
                mensaje="El Equipo '"+equipo.getMarca()+"' ha sido eliminado";
                model.addAttribute("equipo", new Equipo());
            }else if("buscar".equals(accion)){
                Equipo encontrado = equipoService.buscarPorCodigo(codigo);
                if(encontrado != null){
                    model.addAttribute("equipo", encontrado);
                    mensaje="Equipo encontrado";
                }else{
                    mensaje="No se encontró un equipo con el codigo: "+codigo;
                    tipoMensaje="error";
                    model.addAttribute("equipo", equipo);
                }
            }else if("listar".equals(accion)){
                List<Equipo> lista=equipoService.listarEquipos();
                model.addAttribute("listaEquipos", lista);
                return "list/listaEquipos";
            }
        } catch (Exception e) {
            tipoMensaje="error";
            String errStr = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if(errStr.contains("duplicate")){
                if(errStr.contains("codigo")){
                    mensaje="Error, ya existe una equipo con el codigo '"+equipo.getCodigo()+"' ingresado";
                }else if(errStr.contains("proveedor")){
                    mensaje="Error, ya existe una equipo con el proveedor '"+equipo.getProveedor() +"' ingresado";
                }
            }else{
                mensaje="Error, "+e.getMessage();
            }
            model.addAttribute("equipo", equipo);
        }
        model.addAttribute("listaProveedores", proveedorService.listarProveedores());
        model.addAttribute("listaUbicaciones", ubicacionService.listarUbicaciones());
        model.addAttribute("mensaje",mensaje);
        model.addAttribute("tipoMensaje",tipoMensaje);
        return "equipos";
    }
}
