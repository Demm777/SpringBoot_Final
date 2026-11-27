package com.example.demo.util;

import com.example.demo.model.Equipo;
import com.example.demo.model.Parte;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.awt.Color;
import java.io.OutputStream;
import java.util.List;

public class ExportadorReportes {

    // =========================================================================
    // 1. REPORTES DE LISTA DE EQUIPOS (EXCEL / PDF)
    // =========================================================================

    public static void exportarEquiposExcel(List<Equipo> equipos, String titulo, OutputStream outputStream) throws Exception {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet hoja = workbook.createSheet("Equipos");
            CellStyle estiloHeader = crearEstiloEncabezado(workbook);

            Row filaTitulo = hoja.createRow(0);
            Cell cellTitulo = filaTitulo.createCell(0);
            cellTitulo.setCellValue(titulo);
            cellTitulo.setCellStyle(estiloHeader);

            Row filaHeader = hoja.createRow(2);
            String[] columnas = {"Código", "Marca", "Modelo", "Tipo", "Ubicación", "Cuentadante"};
            for (int i = 0; i < columnas.length; i++) {
                Cell celda = filaHeader.createCell(i);
                celda.setCellValue(columnas[i]);
                celda.setCellStyle(estiloHeader);
            }

            int numFila = 3;
            if (equipos != null) {
                for (Equipo e : equipos) {
                    Row fila = hoja.createRow(numFila++);
                    fila.createCell(0).setCellValue(e.getCodigo() != null ? e.getCodigo() : "N/A");
                    fila.createCell(1).setCellValue(e.getMarca() != null ? e.getMarca() : "N/A");
                    fila.createCell(2).setCellValue(e.getModelo() != null ? e.getModelo() : "N/A");
                    fila.createCell(3).setCellValue(e.getTipo() != null ? e.getTipo() : "N/A");

                    String ubicacion = (e.getUbicacion() != null) ? e.getUbicacion().getNombre() : "Sin Ubicación";
                    fila.createCell(4).setCellValue(ubicacion);

                    String cuentadante = (e.getUbicacion() != null && e.getUbicacion().getEncargado() != null)
                            ? e.getUbicacion().getEncargado().getNombres() + " " + e.getUbicacion().getEncargado().getApellidos()
                            : "Sin Cuentadante";
                    fila.createCell(5).setCellValue(cuentadante);
                }
            }

            for (int i = 0; i < columnas.length; i++) hoja.autoSizeColumn(i);
            workbook.write(outputStream);
        }
    }

    public static void exportarEquiposPDF(List<Equipo> equipos, String tituloReporte, OutputStream outputStream) throws Exception {
        Document document = new Document(PageSize.A4.rotate());
        PdfWriter.getInstance(document, outputStream);
        document.open();

        Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, Color.BLUE);
        Paragraph titulo = new Paragraph(tituloReporte, fuenteTitulo);
        titulo.setAlignment(Paragraph.ALIGN_CENTER);
        titulo.setSpacingAfter(20);
        document.add(titulo);

        PdfPTable tabla = new PdfPTable(6);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[]{2f, 2f, 2f, 2f, 3f, 3f});

        Font fuenteCabecera = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.WHITE);
        Color colorCabecera = new Color(41, 128, 185);

        String[] columnas = {"Código", "Marca", "Modelo", "Tipo", "Ubicación", "Cuentadante"};
        for (String col : columnas) {
            PdfPCell celda = new PdfPCell(new Phrase(col, fuenteCabecera));
            celda.setBackgroundColor(colorCabecera);
            celda.setPadding(6);
            celda.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
            tabla.addCell(celda);
        }

        Font fuenteCuerpo = FontFactory.getFont(FontFactory.HELVETICA, 9, Color.BLACK);
        if (equipos != null) {
            for (Equipo e : equipos) {
                tabla.addCell(new Phrase(e.getCodigo() != null ? e.getCodigo() : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(e.getMarca() != null ? e.getMarca() : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(e.getModelo() != null ? e.getModelo() : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(e.getTipo() != null ? e.getTipo() : "N/A", fuenteCuerpo));

                String ubicacion = (e.getUbicacion() != null) ? e.getUbicacion().getNombre() : "Sin Ubicación";
                tabla.addCell(new Phrase(ubicacion, fuenteCuerpo));

                String cuentadante = (e.getUbicacion() != null && e.getUbicacion().getEncargado() != null)
                        ? e.getUbicacion().getEncargado().getNombres() + " " + e.getUbicacion().getEncargado().getApellidos()
                        : "Sin Cuentadante";
                tabla.addCell(new Phrase(cuentadante, fuenteCuerpo));
            }
        }

        document.add(tabla);
        document.close();
    }

    // =========================================================================
    // 2. FICHA TÉCNICA DEL EQUIPO (EQUIPO + PARTES)
    // =========================================================================

    public static void exportarFichaTecnicaExcel(Equipo equipo, List<Parte> partes, OutputStream outputStream) throws Exception {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet hoja = workbook.createSheet("Ficha Técnica");
            CellStyle estiloHeader = crearEstiloEncabezado(workbook);

            CellStyle estiloNegrita = workbook.createCellStyle();
            org.apache.poi.ss.usermodel.Font fuenteNegrita = workbook.createFont();
            fuenteNegrita.setBold(true);
            estiloNegrita.setFont(fuenteNegrita);

            int rowIdx = 0;

            Row fila0 = hoja.createRow(rowIdx++);
            Cell celdaTitulo = fila0.createCell(0);
            celdaTitulo.setCellValue("FICHA TÉCNICA DEL EQUIPO: " + (equipo != null ? equipo.getCodigo() : ""));
            celdaTitulo.setCellStyle(estiloHeader);

            rowIdx++;

            if (equipo != null) {
                Row r1 = hoja.createRow(rowIdx++);
                Cell c1 = r1.createCell(0); c1.setCellValue("Código:"); c1.setCellStyle(estiloNegrita);
                r1.createCell(1).setCellValue(equipo.getCodigo());

                Row r2 = hoja.createRow(rowIdx++);
                Cell c2 = r2.createCell(0); c2.setCellValue("Marca / Modelo:"); c2.setCellStyle(estiloNegrita);
                r2.createCell(1).setCellValue(equipo.getMarca() + " " + (equipo.getModelo() != null ? equipo.getModelo() : ""));

                Row r3 = hoja.createRow(rowIdx++);
                Cell c3 = r3.createCell(0); c3.setCellValue("Tipo:"); c3.setCellStyle(estiloNegrita);
                r3.createCell(1).setCellValue(equipo.getTipo());

                String ubicacion = (equipo.getUbicacion() != null) ? equipo.getUbicacion().getNombre() : "Sin Ubicación";
                Row r4 = hoja.createRow(rowIdx++);
                Cell c4 = r4.createCell(0); c4.setCellValue("Ubicación:"); c4.setCellStyle(estiloNegrita);
                r4.createCell(1).setCellValue(ubicacion);
            }

            rowIdx++;

            Row filaHeaderPartes = hoja.createRow(rowIdx++);
            String[] columnas = {"Código Parte", "Nombre de Parte", "Marca"};
            for (int i = 0; i < columnas.length; i++) {
                Cell c = filaHeaderPartes.createCell(i);
                c.setCellValue(columnas[i]);
                c.setCellStyle(estiloHeader);
            }

            if (partes != null && !partes.isEmpty()) {
                for (Parte p : partes) {
                    Row f = hoja.createRow(rowIdx++);
                    f.createCell(0).setCellValue(p.getCodigo() != null ? p.getCodigo() : "N/A");
                    f.createCell(1).setCellValue(p.getNombre() != null ? p.getNombre() : "N/A");
                    f.createCell(2).setCellValue(p.getMarca() != null ? p.getMarca() : "N/A");
                }
            } else {
                Row f = hoja.createRow(rowIdx++);
                f.createCell(0).setCellValue("Sin partes registradas.");
            }

            for (int i = 0; i < 3; i++) hoja.autoSizeColumn(i);
            workbook.write(outputStream);
        }
    }

    public static void exportarFichaTecnicaPDF(Equipo equipo, List<Parte> partes, OutputStream outputStream) throws Exception {
        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, outputStream);
        document.open();

        Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, Color.BLUE);
        Paragraph titulo = new Paragraph("Ficha Técnica del Equipo: " + (equipo != null ? equipo.getCodigo() : ""), fuenteTitulo);
        titulo.setAlignment(Paragraph.ALIGN_CENTER);
        titulo.setSpacingAfter(15);
        document.add(titulo);

        if (equipo != null) {
            Font fuenteEtiqueta = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, Color.BLACK);
            Font fuenteValor = FontFactory.getFont(FontFactory.HELVETICA, 11, Color.DARK_GRAY);

            Paragraph info = new Paragraph();
            info.setSpacingAfter(15);
            info.add(new Phrase("Información General del Equipo\n\n", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13, Color.BLACK)));
            info.add(new Phrase("Código: ", fuenteEtiqueta));
            info.add(new Phrase(equipo.getCodigo() + "\n", fuenteValor));
            info.add(new Phrase("Marca / Modelo: ", fuenteEtiqueta));
            info.add(new Phrase(equipo.getMarca() + " " + (equipo.getModelo() != null ? equipo.getModelo() : "") + "\n", fuenteValor));
            info.add(new Phrase("Tipo: ", fuenteEtiqueta));
            info.add(new Phrase(equipo.getTipo() + "\n", fuenteValor));

            String ubicacion = (equipo.getUbicacion() != null) ? equipo.getUbicacion().getNombre() : "Sin Ubicación";
            info.add(new Phrase("Ubicación: ", fuenteEtiqueta));
            info.add(new Phrase(ubicacion + "\n", fuenteValor));

            document.add(info);
        }

        Font fuenteSub = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, Color.BLACK);
        Paragraph sub = new Paragraph("Partes / Componentes del Equipo", fuenteSub);
        sub.setSpacingAfter(10);
        document.add(sub);

        PdfPTable tabla = new PdfPTable(3);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[]{3f, 4f, 4f});

        Font fuenteCabecera = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.WHITE);
        Color colorCabecera = new Color(41, 128, 185);

        String[] columnas = {"Código", "Nombre", "Marca"};
        for (String col : columnas) {
            PdfPCell celda = new PdfPCell(new Phrase(col, fuenteCabecera));
            celda.setBackgroundColor(colorCabecera);
            celda.setPadding(6);
            tabla.addCell(celda);
        }

        Font fuenteCuerpo = FontFactory.getFont(FontFactory.HELVETICA, 9, Color.BLACK);
        if (partes != null && !partes.isEmpty()) {
            for (Parte p : partes) {
                tabla.addCell(new Phrase(p.getCodigo() != null ? p.getCodigo() : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(p.getNombre() != null ? p.getNombre() : "N/A", fuenteCuerpo));
                tabla.addCell(new Phrase(p.getMarca() != null ? p.getMarca() : "N/A", fuenteCuerpo));
            }
        } else {
            PdfPCell celdaVacia = new PdfPCell(new Phrase("Sin partes registradas.", fuenteCuerpo));
            celdaVacia.setColspan(3);
            celdaVacia.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
            tabla.addCell(celdaVacia);
        }

        document.add(tabla);
        document.close();
    }

    private static CellStyle crearEstiloEncabezado(Workbook workbook) {
        CellStyle estiloHeader = workbook.createCellStyle();
        org.apache.poi.ss.usermodel.Font fuenteHeader = workbook.createFont();
        fuenteHeader.setBold(true);
        fuenteHeader.setColor(IndexedColors.WHITE.getIndex());
        estiloHeader.setFont(fuenteHeader);
        estiloHeader.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        estiloHeader.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        return estiloHeader;
    }
}