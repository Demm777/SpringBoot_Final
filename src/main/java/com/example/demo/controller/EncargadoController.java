package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.model.Encargado;
import com.example.demo.service.Interface.IEncargadoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

@Controller 
@RequestMapping ("/encargados")
public class EncargadoController{
    private final IEncargadoService encargadoService;

    public EncargadoController(IEncargadoService encargadoService) {
        this.encargadoService = encargadoService;
    }

    @GetMapping
    public String verFormulario(Model model) {
        model.addAttribute("encargado", new Encargado());
        return  "encargados";
    }

    @PostMapping
    public String procesarAccion(@RequestParam (required = false) String accion,
                                 @RequestParam (required = false) String documento,
                                 @ModelAttribute Encargado encargado,
                                 Model model) {
        String mensaje="";
        String tipoMensaje="exito";
        try {
            if ("crear".equals(accion)) {
                encargadoService.registrarEncargado(encargado);
                mensaje="El Encargado '"+encargado.getNombres()+" "+encargado.getApellidos()+"' ha sido registrado";
                model.addAttribute("encargado", new Encargado());
            }else if("modificar".equals(accion)){
                encargadoService.modificarEncargado(encargado);
                mensaje="El Encargado '"+encargado.getNombres()+" "+encargado.getApellidos()+"' ha sido modificado";
                model.addAttribute("encargado", new Encargado());
            }else if("eliminar".equals(accion)){
                encargadoService.removerEncargado(encargado.getIdEncargado());
                mensaje="El Encargado '"+encargado.getNombres()+" "+encargado.getApellidos()+"' ha sido eliminado";
                model.addAttribute("encargado", new Encargado());
            }else if("buscar".equals(accion)){
                Encargado encontrado = encargadoService.buscarPorDocumento(documento);
                if(encontrado != null){
                    model.addAttribute("encargado", encontrado);
                    mensaje="Encargado encontrado";
                }else{
                    mensaje="No se encontró un encargado con el documento: "+documento;
                    tipoMensaje="error";
                    model.addAttribute("encargado", encargado);
                }
            }else if("listar".equals(accion)){
                List<Encargado> lista=encargadoService.listarEncargados();
                model.addAttribute("listaEncargados", lista);
                return "list/listaEncargados";
            }
        } catch (Exception e) {
            tipoMensaje="error";
            String errStr = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if(errStr.contains("duplicate")){
                if(errStr.contains("correo")){
                    mensaje="Error, ya existe un encargado con el correo '"+encargado.getCorreo()+"' ingresado";
                }else if(errStr.contains("documento")){
                    mensaje="Error, ya existe un encargado con el documento '"+encargado.getDocumento()+"' ingresado";
                }
            }else{
                mensaje="Error, "+e.getMessage();
            }
            model.addAttribute("encargado", encargado);
        }
        model.addAttribute("mensaje",mensaje);
        model.addAttribute("tipoMensaje",tipoMensaje);
        return "encargados";
    }
}
