package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Parte;
import com.example.demo.service.Interface.IEquipoService;
import com.example.demo.service.Interface.IParteService;
import com.example.demo.service.Interface.IProveedorService;

@Controller 
@RequestMapping ("/partes")
public class ParteController {
    private final IParteService parteService;
    private final IEquipoService equipoService;
    private final IProveedorService proveedorService;

    public ParteController(IParteService parteService, IEquipoService equipoService, IProveedorService proveedorService) {
        this.parteService = parteService;
        this.equipoService = equipoService;
        this.proveedorService = proveedorService;
    }

    @GetMapping
    public String verFormulario(Model model) {
        model.addAttribute("parte", new Parte());
        model.addAttribute("listaEquipos", equipoService.listarEquipos());
        model.addAttribute("listaProveedores", proveedorService.listarProveedores());
        return  "partes";
    }

    @PostMapping
    public String procesarAccion(@RequestParam (required = false) String accion,
                                 @RequestParam (required = false) String codigo,
                                 @ModelAttribute Parte parte,
                                 Model model) {
        String mensaje="";
        String tipoMensaje="exito";
        try {
            if ("crear".equals(accion)) {
                parteService.registrarParte(parte);
                mensaje="La Parte '"+parte.getNombre()+"' ha sido registrada";
                model.addAttribute("parte", new Parte());
            }else if("modificar".equals(accion)){
                parteService.modificarParte(parte);
                mensaje="La Parte '"+parte.getNombre()+"' ha sido modificada";
                model.addAttribute("parte", new Parte());
            }else if("eliminar".equals(accion)){
                parteService.removerParte(parte.getIdParte());
                mensaje="La Parte '"+parte.getNombre()+"' ha sido eliminada";
                model.addAttribute("parte", new Parte());
            }else if("buscar".equals(accion)){
                Parte encontrado = parteService.buscarPorCodigo(codigo);
                if(encontrado != null){
                    model.addAttribute("parte", encontrado);
                    mensaje="Parte encontrada";
                }else{
                    mensaje="No se encontró un parte con el codigo: "+codigo;
                    tipoMensaje="error";
                    model.addAttribute("parte", parte);
                }
            }else if("listar".equals(accion)){
                List<Parte> lista=parteService.listarPartes();
                model.addAttribute("listaPartes", lista);
                return "list/listaPartes";
            }
        } catch (Exception e) {
            tipoMensaje="error";
            String errStr = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if(errStr.contains("duplicate")){
                if(errStr.contains("codigo")){
                    mensaje="Error, ya existe una parte con el codigo '"+parte.getCodigo()+"' ingresado";
                }else if(errStr.contains("proveedor")){
                    mensaje="Error, ya existe una parte con el proveedor '"+parte.getProveedor() +"' ingresado";
                }
            }else{
                mensaje="Error, "+e.getMessage();
            }
            model.addAttribute("parte", parte);
        }
        model.addAttribute("listaEquipos", equipoService.listarEquipos());
        model.addAttribute("listaProveedores", proveedorService.listarProveedores());
        model.addAttribute("mensaje",mensaje);
        model.addAttribute("tipoMensaje",tipoMensaje);
        return "partes";
    }
}
