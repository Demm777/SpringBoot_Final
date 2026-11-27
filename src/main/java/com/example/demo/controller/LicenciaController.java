package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Licencia;
import com.example.demo.service.Interface.IEquipoService;
import com.example.demo.service.Interface.ILicenciaService;
import com.example.demo.service.Interface.IProveedorService;

@Controller 
@RequestMapping ("/licencias")
public class LicenciaController {
    private final ILicenciaService licenciaService;
    private final IEquipoService equipoService;
    private final IProveedorService proveedorService;

    public LicenciaController(ILicenciaService licenciaService, IEquipoService equipoService, IProveedorService proveedorService) {
        this.licenciaService = licenciaService;
        this.equipoService = equipoService;
        this.proveedorService = proveedorService;
    }

    @GetMapping
    public String verFormulario(Model model) {
        model.addAttribute("licencia", new Licencia());
        model.addAttribute("listaEquipos", equipoService.listarEquipos());
        model.addAttribute("listaProveedores", proveedorService.listarProveedores());
        return  "licencias";
    }

    @PostMapping
    public String procesarAccion(@RequestParam (required = false) String accion,
                                 @RequestParam (required = false) String codigo,
                                 @ModelAttribute Licencia licencia,
                                 Model model) {
        String mensaje="";
        String tipoMensaje="exito";
        try {
            if ("crear".equals(accion)) {
                licenciaService.registrarLicencia(licencia);
                mensaje="La Licencia '"+licencia.getNombre()+"' ha sido registrada";
                model.addAttribute("licencia", new Licencia());
            }else if("modificar".equals(accion)){
                licenciaService.modificarLicencia(licencia);
                mensaje="La Licencia '"+licencia.getNombre()+"' ha sido modificada";
                model.addAttribute("licencia", new Licencia());
            }else if("eliminar".equals(accion)){
                licenciaService.removerLicencia(licencia.getIdLicencia());
                mensaje="La Licencia '"+licencia.getNombre()+"' ha sido eliminada";
                model.addAttribute("licencia", new Licencia());
            }else if("buscar".equals(accion)){
                Licencia encontrado = licenciaService.buscarPorCodigo(codigo);
                if(encontrado != null){
                    model.addAttribute("licencia", encontrado);
                    mensaje="Licencia encontrada";
                }else{
                    mensaje="No se encontró un licencia con el codigo: "+codigo;
                    tipoMensaje="error";
                    model.addAttribute("licencia", licencia);
                }
            }else if("listar".equals(accion)){
                List<Licencia> lista=licenciaService.listarLicencias();
                model.addAttribute("listaLicencias", lista);
                return "list/listaLicencias";
            }
        } catch (Exception e) {
            tipoMensaje="error";
            String errStr = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if(errStr.contains("duplicate")){
                if(errStr.contains("codigo")){
                    mensaje="Error, ya existe una licencia con el codigo '"+licencia.getCodigo()+"' ingresado";
                }else if(errStr.contains("proveedor")){
                    mensaje="Error, ya existe una licencia con el proveedor '"+licencia.getProveedor() +"' ingresado";
                }
            }else{
                mensaje="Error, "+e.getMessage();
            }
            model.addAttribute("licencia", licencia);
        }
        model.addAttribute("listaEquipos", equipoService.listarEquipos());
        model.addAttribute("listaProveedores", proveedorService.listarProveedores());
        model.addAttribute("mensaje",mensaje);
        model.addAttribute("tipoMensaje",tipoMensaje);
        return "licencias";
    }
}
