package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.model.Equipo;
import com.example.demo.model.Parte;
import com.example.demo.service.Interface.IEncargadoService;
import com.example.demo.service.Interface.IEquipoService;
import com.example.demo.service.Interface.IParteService;
import com.example.demo.service.Interface.IProveedorService;
import com.example.demo.service.Interface.IUbicacionService;
import com.example.demo.util.ExportadorReportes;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
@RequestMapping ("/reportes")
public class ReportesController {
    private final IEquipoService equipoService;
    private final IParteService parteService;
    private final IUbicacionService ubicacionService;
    private final IEncargadoService encargadoService;
    private final IProveedorService proveedorService;

    public ReportesController(IEquipoService equipoService, IParteService parteService, IUbicacionService ubicacionService, IEncargadoService encargadoService, IProveedorService proveedorService) {
        this.equipoService = equipoService;
        this.parteService = parteService;
        this.ubicacionService = ubicacionService;
        this.encargadoService = encargadoService;
        this.proveedorService = proveedorService;
    }

    @GetMapping
    public String verFormularioReportes(Model model) {
        cargarCombosFiltros(model);
        return "reportes";
    }

    @PostMapping
    public String generarReporte(@RequestParam(required = false, defaultValue = "") String tipoReporte,
                                @RequestParam(required = false, defaultValue = "pantalla") String formato,
                                @RequestParam(required = false) Integer idUbicacion,
                                @RequestParam(required = false) Integer idEncargado,
                                @RequestParam(required = false) Integer idProveedor,
                                @RequestParam(required = false) String tipoEquipo,
                                @RequestParam(required = false) Integer idEquipoFicha,
                                HttpServletResponse response,
                                Model model) {
        String tituloReporte = "Reporte del inventario";
        List<Equipo> listaEquipos=null;
        List<Parte> listaPartesFicha=null;
        Equipo equipoFicha=null;
        try{
            switch (tipoReporte){
                case "todos_equipos":
                    tituloReporte="listado general de equipos(Total:" +equipoService.contarTotalEquipos()+") ";
                    listaEquipos=equipoService.listarEquipos();
                    break;
                case "equipos_por_ubicacion":
                    if(idUbicacion==null)throw new Exception("Debe seleccionar una Ubicacion");
                    tituloReporte="Equipos por ubicacion";
                    listaEquipos = equipoService.listarUbicacionesPorEquipo(idUbicacion);
                    break;
                case "equipos_por_encargado":
                    if(idEncargado==null)throw new Exception("Debe seleccionar un Encargado");
                    tituloReporte="Equipos por Encargado";
                    listaEquipos = equipoService.listarEncargadosPorEquipo(idEncargado);
                    break;
                case "equipos_por_proveedor":
                    if(idProveedor==null)throw new Exception("Debe seleccionar un Proveedor");
                    tituloReporte="Equipos por Proveedor";
                    listaEquipos = equipoService.listarProveedoresPorEquipo(idProveedor);
                    break;
                case "equipos_por_tipo":
                    if(tipoEquipo==null || tipoEquipo.trim().isEmpty()) throw new Exception("Debe seleccionar un tipo de Equipo");
                    tituloReporte="Equipos por Tipo";
                    listaEquipos = equipoService.listarEquiposPorTipo(tipoEquipo.trim());
                    break;
                case "ficha_tecnica_equipo":
                    if(idEquipoFicha==null)throw new Exception("Debe seleccionar un Equipo");
                    tituloReporte="Ficha Tecnica Proveedor";
                    equipoFicha=equipoService.obtenerEquipo(idEquipoFicha);
                    listaPartesFicha=parteService.listarEquiposPorParte(idEquipoFicha);
                    break;
                default:
                    throw new Exception("Seleccione un reporte valido");
            }
            //exportar archivo excel
            if("excel".equals(formato)){
                response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
                response.setHeader("Content-Disposition", "attachment; filename="+tipoReporte+".xlsx");
                if("ficha_tecnica_equipo".equals(tipoReporte)){
                    ExportadorReportes.exportarFichaTecnicaExcel(equipoFicha, listaPartesFicha, response.getOutputStream());
                }else{
                    ExportadorReportes.exportarEquiposExcel(listaEquipos, tituloReporte, response.getOutputStream());
                }
                return null;
            }
            //esportar pdf
            if("pdf".equals(formato)){
                response.setContentType("application/pdf");
                response.setHeader("Content-Disposition", "attachment; filename="+tipoReporte+".pdf");
                if("ficha_tecnica_equipo".equals(tipoReporte)){
                    ExportadorReportes.exportarFichaTecnicaPDF(equipoFicha, listaPartesFicha, response.getOutputStream());
                }else{
                    ExportadorReportes.exportarEquiposPDF(listaEquipos, tituloReporte, response.getOutputStream());
                }
                return null;
            }
        }catch(Exception e){
            model.addAttribute("mensaje", e.getMessage());
            cargarCombosFiltros(model);
            return "reportes";
        }
        //mostrar en pantalla
        model.addAttribute(tituloReporte, tituloReporte);
        model.addAttribute("listaEquipos", listaEquipos);
        model.addAttribute("equipoFicha", equipoFicha);
        model.addAttribute("listaPartesFicha", listaPartesFicha);

        return "reporte_resultado";
        
    }
    

    private void cargarCombosFiltros(Model model) {
        model.addAttribute("listaUbicaciones", ubicacionService.listarUbicaciones());
        model.addAttribute("listaEncargados", encargadoService.listarEncargados());
        model.addAttribute("listaProveedores", proveedorService.listarProveedores());
        model.addAttribute("listaEquipos", equipoService.listarEquipos());
        model.addAttribute("listaPartes", parteService.listarPartes());
    }
    

}
