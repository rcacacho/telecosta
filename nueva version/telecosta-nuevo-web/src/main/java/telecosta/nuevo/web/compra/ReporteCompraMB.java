package telecosta.nuevo.web.compra;

import jakarta.ejb.EJB;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.servlet.ServletContext;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import tele.costa.nuevo.api.ejb.ComprasBeanLocal;
import tele.costa.nuevo.api.entity.Compra;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.DefaultIndexedColorMap;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;

/**
 *
 * @author rcacacho
 */
@Named("reporteCompraMB")
@ViewScoped
public class ReporteCompraMB implements Serializable {

    @EJB
    private ComprasBeanLocal compraBean;

    private Date fechaIncio;
    private Date fechaFin;
    private final String LOGO = "logo.jpeg";
    private String realPath;
    private String dirSeparator;

    public StreamedContent imprimirExcelCompra() throws IOException {

        List<Compra> listaCompras = compraBean.listCompraByFechaInicioFechaFin(fechaIncio, fechaFin);
        HashMap<Integer, Fila> mapaFilas = new HashMap<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String outputFileName = "Reporte_" + sdf.format(new Date()) + ".xlsx";
        String outputReportFile = getOutputDir() + outputFileName;

        try (SXSSFWorkbook workbook = new SXSSFWorkbook(1000)) {

            Sheet sheet = workbook.createSheet("REPORTE_COMPRAS");

            int rownum = 0;
            int headerNum = 0;

            // Ancho de columnas
            int[] anchos = {
                900, 9000, 9000, 8000, 7000,
                5000, 5000, 7000, 5000, 5000, 12000
            };

            for (int i = 0; i < anchos.length; i++) {
                sheet.setColumnWidth(i, anchos[i]);
            }

            // Mapa de colores
            DefaultIndexedColorMap colorMap = new DefaultIndexedColorMap();

            // Estilo de encabezado
            XSSFCellStyle headerStyleBlanco
                    = (XSSFCellStyle) workbook.createCellStyle();

            XSSFColor colorBlanco = new XSSFColor(
                    new byte[]{(byte) 255, (byte) 250, (byte) 250},
                    colorMap
            );

            headerStyleBlanco.setFillForegroundColor(colorBlanco);
            headerStyleBlanco.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            // Estilo general
            CellStyle cellStyle = workbook.createCellStyle();

            Font font = workbook.createFont();
            cellStyle.setFont(font);

            // Estilo de título
            CellStyle cellStyleTitulo = workbook.createCellStyle();

            Font fontTitulo = workbook.createFont();
            fontTitulo.setBold(true);
            fontTitulo.setFontName("Arial");
            fontTitulo.setFontHeightInPoints((short) 14);

            cellStyleTitulo.setFont(fontTitulo);
            cellStyleTitulo.setAlignment(HorizontalAlignment.LEFT);

            // Estilo numérico
            CellStyle cellStyleNumero = workbook.createCellStyle();

            DataFormat df = workbook.createDataFormat();
            cellStyleNumero.setDataFormat(
                    df.getFormat("###,###,##0.00")
            );

            // Estilo fecha
            CellStyle cellStyleFecha = workbook.createCellStyle();

            CreationHelper createHelper = workbook.getCreationHelper();

            cellStyleFecha.setDataFormat(
                    createHelper.createDataFormat().getFormat("dd/mm/yyyy")
            );

            // Filas iniciales
            for (int i = 1; i < 4; i++) {
                Fila fila = new Fila(sheet.createRow(rownum++));
                Cell cell = fila.getFila().createCell(
                        fila.nextIndex().shortValue()
                );
                cell.setCellValue("");
                cell.setCellStyle(cellStyle);
            }

            // Nombre de empresa
            Fila filaEmpresa = new Fila(sheet.createRow(rownum++));

            Cell cellEmpresa = filaEmpresa.getFila().createCell(
                    filaEmpresa.nextIndex().shortValue()
            );
            cellEmpresa.setCellValue("");
            cellEmpresa.setCellStyle(cellStyle);

            Cell cellEmpresa2 = filaEmpresa.getFila().createCell(
                    filaEmpresa.nextIndex().shortValue()
            );
            cellEmpresa2.setCellValue("");
            cellEmpresa2.setCellStyle(cellStyle);

            Cell cellEmpresa3 = filaEmpresa.getFila().createCell(
                    filaEmpresa.nextIndex().shortValue()
            );
            cellEmpresa3.setCellValue("TELECOSTA");
            cellEmpresa3.setCellStyle(cellStyleTitulo);

            // Título del reporte
            Fila filaTitulo = new Fila(sheet.createRow(rownum++));

            Cell cellTitulo1 = filaTitulo.getFila().createCell(
                    filaTitulo.nextIndex().shortValue()
            );
            cellTitulo1.setCellValue("");
            cellTitulo1.setCellStyle(cellStyle);

            Cell cellTitulo2 = filaTitulo.getFila().createCell(
                    filaTitulo.nextIndex().shortValue()
            );
            cellTitulo2.setCellValue("");
            cellTitulo2.setCellStyle(cellStyle);

            Cell cellTitulo3 = filaTitulo.getFila().createCell(
                    filaTitulo.nextIndex().shortValue()
            );
            cellTitulo3.setCellValue("COMPRAS");
            cellTitulo3.setCellStyle(cellStyleTitulo);

            // Encabezados
            Row encabezados = sheet.createRow(rownum++);

            // Insertar logo
            try (InputStream inputStream
                    = new FileInputStream(getImagesDir() + LOGO)) {

                byte[] bytes = IOUtils.toByteArray(inputStream);

                int pictureIdx = workbook.addPicture(
                        bytes, Workbook.PICTURE_TYPE_JPEG
                );

                Drawing<?> drawing = sheet.createDrawingPatriarch();

                ClientAnchor anchor = workbook.getCreationHelper()
                        .createClientAnchor();

                anchor.setCol1(3);
                anchor.setRow1(1);

                Picture pict = drawing.createPicture(anchor, pictureIdx);
                pict.resize(0.0625);
                ClientAnchor pictureAnchor = (ClientAnchor) pict.getAnchor();
                pictureAnchor.setRow2(pictureAnchor.getRow1() + 3);
                pictureAnchor.setDy2(0);
            }

            // Columnas del reporte
            String[] titulos = {
                "No.",
                "Tipo de Compra",
                "Documento",
                "Proveedor",
                "Bien o Servicio",
                "No. Documento",
                "Serie",
                "No. Comprobante Egreso",
                "Fecha Compra",
                "Monto Compra",
                "Descripción"
            };

            for (String titulo : titulos) {
                Cell celda = encabezados.createCell(headerNum++);
                celda.setCellValue(titulo);
                celda.setCellStyle(headerStyleBlanco);
            }

            // Información de compras
            int correlativo = 1;

            for (Compra reporte : listaCompras) {

                if (!mapaFilas.containsKey(reporte.getIdcompra())) {

                    Fila fila = new Fila(sheet.createRow(rownum++));

                    mapaFilas.put(reporte.getIdcompra(), fila);

                    // No.
                    Cell cell = fila.getFila().createCell(
                            fila.nextIndex().shortValue()
                    );
                    cell.setCellValue(correlativo++);
                    cell.setCellStyle(cellStyle);

                    // Tipo de compra
                    Cell cell1 = fila.getFila().createCell(
                            fila.nextIndex().shortValue()
                    );
                    cell1.setCellValue(reporte.getIdtipocompra().getTipo());
                    cell1.setCellStyle(cellStyle);

                    // Documento
                    Cell cell2 = fila.getFila().createCell(
                            fila.nextIndex().shortValue()
                    );
                    cell2.setCellValue(
                            reporte.getIdtipodocumentocompra().getDocumento()
                    );
                    cell2.setCellStyle(cellStyle);

                    // Proveedor
                    Cell cell3 = fila.getFila().createCell(
                            fila.nextIndex().shortValue()
                    );
                    cell3.setCellValue(reporte.getIdproveedor().getNombre());
                    cell3.setCellStyle(cellStyle);

                    // Bien o servicio
                    Cell cell4 = fila.getFila().createCell(
                            fila.nextIndex().shortValue()
                    );

                    if (reporte.getBienoservicio() != null) {
                        cell4.setCellValue(reporte.getBienoservicio());
                        cell4.setCellStyle(cellStyleNumero);
                    } else {
                        cell4.setCellValue("");
                        cell4.setCellStyle(cellStyle);
                    }

                    // Número de documento
                    Cell cell5 = fila.getFila().createCell(
                            fila.nextIndex().shortValue()
                    );

                    if (reporte.getNodocumento() != null) {
                        cell5.setCellValue(reporte.getNodocumento());
                    } else {
                        cell5.setCellValue("");
                    }
                    cell5.setCellStyle(cellStyle);

                    // Serie
                    Cell cell6 = fila.getFila().createCell(
                            fila.nextIndex().shortValue()
                    );

                    if (reporte.getSerie() != null) {
                        cell6.setCellValue(reporte.getSerie());
                    } else {
                        cell6.setCellValue("");
                    }
                    cell6.setCellStyle(cellStyle);

                    // Comprobante de egreso
                    Cell cell7 = fila.getFila().createCell(
                            fila.nextIndex().shortValue()
                    );

                    if (reporte.getNocomprobanteegreso() != null) {
                        cell7.setCellValue(reporte.getNocomprobanteegreso());
                    } else {
                        cell7.setCellValue("");
                    }
                    cell7.setCellStyle(cellStyle);

                    // Fecha de compra
                    Cell cell8 = fila.getFila().createCell(
                            fila.nextIndex().shortValue()
                    );

                    if (reporte.getFechacompra() != null) {
                        cell8.setCellValue(reporte.getFechacompra());
                        cell8.setCellStyle(cellStyleFecha);
                    } else {
                        cell8.setCellValue("");
                        cell8.setCellStyle(cellStyle);
                    }

                    // Monto
                    Cell cell9 = fila.getFila().createCell(
                            fila.nextIndex().shortValue()
                    );
                    cell9.setCellValue(reporte.getMontocompra());
                    cell9.setCellStyle(cellStyleNumero);

                    // Descripción
                    Cell cell10 = fila.getFila().createCell(
                            fila.nextIndex().shortValue()
                    );

                    if (reporte.getDescripcion() != null) {
                        cell10.setCellValue(reporte.getDescripcion());
                    } else {
                        cell10.setCellValue("");
                    }
                    cell10.setCellStyle(cellStyle);
                }
            }

            // Generar archivo
            try (FileOutputStream out
                    = new FileOutputStream(outputReportFile)) {

                workbook.write(out);
            }
        }

        // Retornar archivo generado
        FileInputStream stream = new FileInputStream(outputReportFile);
        return DefaultStreamedContent.builder()
                .name(outputFileName)
                .contentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
                .stream(() -> {
                    try {
                        return new FileInputStream(outputReportFile);
                    } catch (IOException e) {
                        throw new UncheckedIOException(e);
                    }
                })
                .build();
    }

    public String getOutputDir() {
        return Path.of(getRealPath(), "resources", "reports", "generated").toString() + getDirSeparator();
    }

    public String getImagesDir() {
        return Path.of(getRealPath(), "resources", "images").toString() + getDirSeparator();
    }

    public String getRealPath() {
        if (realPath == null) {
            realPath = ((ServletContext) (FacesContext.getCurrentInstance()).getExternalContext().getContext()).getRealPath("/");
        }
        return this.realPath;
    }

    public String getDirSeparator() {
        if (dirSeparator == null) {
            dirSeparator = System.getProperty("file.separator");
        }
        return this.dirSeparator;
    }

    class Fila {

        int cellIndex;
        Row fila;
        BigDecimal total;
        Integer cantidad;

        public Fila() {
            cellIndex = 0;
            total = new BigDecimal(0);
            cantidad = 0;
        }

        public Fila(Row fila) {
            this();
            this.fila = fila;
        }

        public void incrementarMonto(BigDecimal monto) {
            total = total.add(monto);
        }

        public void incrementarCantidad(Integer cantidad) {
            this.cantidad += cantidad;
        }

        public Integer nextIndex() {
            return cellIndex++;
        }

        public Integer getCellIndex() {
            return cellIndex;
        }

        public Row getFila() {
            return fila;
        }

        public void setFila(Row fila) {
            this.fila = fila;
        }

        public BigDecimal getTotal() {
            return total;
        }

        public Integer getCantidad() {
            return cantidad;
        }
    }

    /*Metodos getters y setters*/
    public Date getFechaIncio() {
        return fechaIncio;
    }

    public void setFechaIncio(Date fechaIncio) {
        this.fechaIncio = fechaIncio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

}
