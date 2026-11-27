package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Ubicacion;
import com.example.demo.service.Interface.IEncargadoService;
import com.example.demo.service.Interface.IUbicacionService;

@Controller 
@RequestMapping ("/ubicaciones")
public class UbicacionController {
    private final IUbicacionService ubicacionService;
    private final IEncargadoService encargadoService;

    public UbicacionController(IEncargadoService encargadoService ,IUbicacionService ubicacionService) {
        this.encargadoService = encargadoService;
        this.ubicacionService = ubicacionService;
    }

    @GetMapping
    public String verFormulario(Model model) {
        model.addAttribute("ubicacion", new Ubicacion());
        model.addAttribute("listaEncargados", encargadoService.listarEncargados());
        return  "ubicaciones";
    }

    @PostMapping
    public String procesarAccion(@RequestParam (required = false) String accion,
                                 @RequestParam (required = false) String codigo,
                                 @ModelAttribute Ubicacion ubicacion,
                                 Model model) {
        String mensaje="";
        String tipoMensaje="exito";
        try {
            if ("crear".equals(accion)) {
                ubicacionService.registrarUbicacion(ubicacion);
                mensaje="La Ubicacion '"+ubicacion.getNombre()+"' ha sido registrado";
                model.addAttribute("ubicacion", new Ubicacion());
            }else if("modificar".equals(accion)){
                ubicacionService.modificarUbicacion(ubicacion);
                mensaje="La Ubicacion '"+ubicacion.getNombre()+"' ha sido modificado";
                model.addAttribute("ubicacion", new Ubicacion());
            }else if("eliminar".equals(accion)){
                ubicacionService.removerUbicacion(ubicacion.getIdUbicacion());
                mensaje="La Ubicacion '"+ubicacion.getNombre()+"' ha sido eliminado";
                model.addAttribute("ubicacion", new Ubicacion());
            }else if("buscar".equals(accion)){
                Ubicacion encontrado = ubicacionService.buscarPorCodigo(codigo);
                if(encontrado != null){
                    model.addAttribute("ubicacion", encontrado);
                    mensaje="Ubicacion encontrado";
                }else{
                    mensaje="No se encontró un ubicacion con el codigo: "+codigo;
                    tipoMensaje="error";
                    model.addAttribute("ubicacion", ubicacion);
                }
            }else if("listar".equals(accion)){
                List<Ubicacion> lista=ubicacionService.listarUbicaciones();
                model.addAttribute("listaUbicaciones", lista);
                return "list/listaUbicaciones";
            }
        } catch (Exception e) {
            tipoMensaje="error";
            String errStr = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if(errStr.contains("duplicate")){
                if(errStr.contains("codigo")){
                    mensaje="Error, ya existe una ubicacion con el codigo '"+ubicacion.getCodigo()+"' ingresado";
                }else if(errStr.contains("encargado")){
                    mensaje="Error, ya existe una ubicacion con el encargado '"+ubicacion.getEncargado()+"' ingresado";
                }
            }else{
                mensaje="Error, "+e.getMessage();
            }
            model.addAttribute("ubicacion", ubicacion);
        }
        model.addAttribute("listaEncargados", encargadoService.listarEncargados());
        model.addAttribute("mensaje",mensaje);
        model.addAttribute("tipoMensaje",tipoMensaje);
        return "ubicaciones";
    }
}
