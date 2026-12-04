package telecosta.nuevo.web.caja;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.ejb.EJB;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.servlet.ServletContext;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import javax.sql.DataSource;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.Color;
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
import org.apache.poi.ss.util.CellUtil;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.DefaultIndexedColorMap;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;
import tele.costa.nuevo.api.ejb.CajaBeanLocal;
import tele.costa.nuevo.api.ejb.CatalogoBeanLocal;
import tele.costa.nuevo.api.entity.Cajaagencia;
import tele.costa.nuevo.api.entity.Municipio;
import tele.costa.nuevo.api.entity.Sectorpago;
import telecosta.nuevo.web.utils.JasperUtil;
import telecosta.nuevo.web.utils.JsfUtil;
import telecosta.nuevo.web.utils.ReporteJasper;
import telecosta.nuevo.web.utils.SesionUsuarioMB;

/**
 *
 * @author rcacacho
 */
@Named("reporteCajaMB")
@ViewScoped
public class ReporteCajaMB implements Serializable {

    private static final Logger log = LogManager.getLogger(ReporteCajaMB.class);

    @EJB
    private CatalogoBeanLocal catalogoBean;
    @EJB
    private CajaBeanLocal cajaBean;

    @Resource(lookup = "jdbc/telecosta")
    private DataSource dataSource;

    private Date fechaInicio;
    private Date fechaFin;
    private List<Municipio> listMunicipios;
    private Municipio municipioSelected;
    private Integer idSectorPago;
    private List<Sectorpago> listSectorPago;
    private final String LOGO = "logo.jpeg";
    private String realPath;
    private String dirSeparator;

    @PostConstruct
    void cargarDatos() {
        listMunicipios = catalogoBean.listMunicipioByIdDepartamento(1);
    }

    public void cargarSector() {
        listSectorPago = catalogoBean.listSectorPagoByIdMunicipio(municipioSelected.getIdmunicipio());
    }

    public StreamedContent reporteCaja() {
        try {
            String nombreReporte = "";
            String fe = "";
            String fe2 = "";

            if (fechaInicio != null && fechaFin != null) {
                if (idSectorPago != null) {
                    nombreReporte = "rptCajaAgenciaFechasSector";
                } else {
                    nombreReporte = "rptCajaAgenciaFechas";
                }

                Calendar c = Calendar.getInstance();
                c.setTime(fechaInicio);
                c.set(Calendar.HOUR_OF_DAY, 0);
                c.set(Calendar.MINUTE, 0);
                c.set(Calendar.SECOND, 0);
                fechaInicio = c.getTime();

                Calendar c1 = Calendar.getInstance();
                c1.setTime(fechaFin);
                c1.set(Calendar.HOUR_OF_DAY, 23);
                c1.set(Calendar.MINUTE, 59);
                c1.set(Calendar.SECOND, 59);
                fechaFin = c1.getTime();

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                fe = sdf.format(fechaInicio);
                fe2 = sdf.format(fechaFin);
            } else {
                nombreReporte = "rptCajaAgenciaSector";
            }

            ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext();
            String realPath = servletContext.getRealPath("/");

            String nombreArchivo = "CajaAgencia.pdf";
            HashMap parametros = new HashMap();
            parametros.put("IMAGE", "logo.jpeg");
            parametros.put("DIRECTORIO", realPath + File.separator + "resources" + File.separator + "images" + File.separator);
            parametros.put("USUARIO", SesionUsuarioMB.getUserName());

            if (fechaInicio != null && fechaFin != null) {
                parametros.put("FECHA_INICIO", fe);
                parametros.put("FECHA_FIN", fe2);
            }

            if (idSectorPago != null) {
                parametros.put("ID_SECTOR_PAGO", idSectorPago);
            }

            ReporteJasper reporteJasper = JasperUtil.jasperReportPDF(nombreReporte, nombreArchivo, parametros, dataSource);
            FileInputStream stream = new FileInputStream(realPath + "resources/reports/" + reporteJasper.getFileName());
            return DefaultStreamedContent.builder()
                    .contentType("application/pdf")
                    .name(reporteJasper.getFileName())
                    .stream(() -> stream)
                    .build();
        } catch (Exception ex) {
            log.error(ex);
            JsfUtil.addErrorMessage("Ocurrio un error al generar el pdf del reporte");
        }
        return null;
    }

    public StreamedContent imprimirExcelCompra() throws IOException {
        List<Cajaagencia> listaCaja = null;

        if (fechaInicio != null && fechaFin != null && idSectorPago != null) {
            listaCaja = cajaBean.listCajaByFechasAndSector(fechaInicio, fechaFin, idSectorPago);
        } else if (fechaInicio != null && fechaFin != null) {
            listaCaja = cajaBean.listCajaByFechas(fechaInicio, fechaFin);
        } else if (idSectorPago != null) {
            listaCaja = cajaBean.listCajaBySector(idSectorPago);
        }

        HashMap<Integer, Fila> mapaFilas = new HashMap<>();

        // En POI 5/6 es recomendable usar SXSSFWorkbookBuilder o new SXSSFWorkbook(1000)
        try (SXSSFWorkbook workbook = new SXSSFWorkbook(1000)) {
            workbook.setCompressTempFiles(true);
            Sheet sheet = workbook.createSheet("REPORTE_CAJA");

            int rownum = 0;
            int headerNum = 0;

            sheet.setColumnWidth(0, 900);
            sheet.setColumnWidth(1, 5000);
            sheet.setColumnWidth(2, 9000);
            sheet.setColumnWidth(3, 9000);
            sheet.setColumnWidth(4, 4000);
            sheet.setColumnWidth(5, 4000);
            sheet.setColumnWidth(6, 3000);
            sheet.setColumnWidth(7, 3000);
            sheet.setColumnWidth(8, 3000);
            sheet.setColumnWidth(9, 7000);
            sheet.setColumnWidth(10, 7000);
            sheet.setColumnWidth(11, 12000);

            DefaultIndexedColorMap colorMap = new DefaultIndexedColorMap();
            XSSFColor colorAzul = new XSSFColor(new byte[]{(byte) 0, (byte) 56, (byte) 123}, colorMap);
            XSSFColor colorBlancoRGB = new XSSFColor(new byte[]{(byte) 255, (byte) 250, (byte) 250}, colorMap);

            CellStyle headerStyle = workbook.createCellStyle();
            ((XSSFCellStyle) headerStyle).setFillForegroundColor(colorAzul);
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            CellStyle headerStyleBlanco = workbook.createCellStyle();
            ((XSSFCellStyle) headerStyleBlanco).setFillForegroundColor(colorBlancoRGB);
            headerStyleBlanco.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            Font font = workbook.createFont();
            font.setFontName("Arial");

            CellStyle cellStyle = workbook.createCellStyle();
            ((XSSFCellStyle) cellStyle).setFillForegroundColor(colorBlancoRGB);
            cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            cellStyle.setFont(font);

            Font fontTitulo = workbook.createFont();
            fontTitulo.setBold(true);
            fontTitulo.setFontName("Arial");
            fontTitulo.setFontHeightInPoints((short) 14);

            CellStyle cellStyleTitulo = workbook.createCellStyle();
            ((XSSFCellStyle) cellStyleTitulo).setFillForegroundColor(colorBlancoRGB);
            cellStyleTitulo.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            cellStyleTitulo.setFont(fontTitulo);

            DataFormat df = workbook.createDataFormat();
            CellStyle cellStyleNumero = workbook.createCellStyle();
            ((XSSFCellStyle) cellStyleNumero).setFillForegroundColor(colorBlancoRGB);
            cellStyleNumero.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            cellStyleNumero.setDataFormat(df.getFormat("###,###,##0.00"));

            CreationHelper createHelper = workbook.getCreationHelper();
            CellStyle cellStyleFecha = workbook.createCellStyle();
            ((XSSFCellStyle) cellStyleFecha).setFillForegroundColor(colorBlancoRGB);
            cellStyleFecha.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            cellStyleFecha.setDataFormat(createHelper.createDataFormat().getFormat("dd/mm/yyyy"));

            for (int i = 1; i < 4; i++) {
                Fila fila = new Fila(sheet.createRow(rownum++));
                Cell cell = fila.getFila().createCell(fila.nextIndex());
                cell.setCellValue("");
                cell.setCellStyle(cellStyle);
            }

            // Fila TELECOSTA
            {
                Fila fila = new Fila(sheet.createRow(rownum++));
                Cell cell = fila.getFila().createCell(fila.nextIndex());
                cell.setCellValue("");
                cell.setCellStyle(cellStyle);

                Cell cell13 = fila.getFila().createCell(fila.nextIndex());
                cell13.setCellValue("");
                cell13.setCellStyle(cellStyle);

                Cell cell11 = fila.getFila().createCell(fila.nextIndex());
                cell11.setCellValue("TELECOSTA");
                cell11.setCellStyle(cellStyleTitulo);
                CellUtil.setAlignment(cell11, HorizontalAlignment.LEFT);
            }

            // Fila CAJA AGENCIA
            {
                Fila fila = new Fila(sheet.createRow(rownum++));
                Cell cell12 = fila.getFila().createCell(fila.nextIndex());
                cell12.setCellValue("");
                cell12.setCellStyle(cellStyle);

                Cell cell17 = fila.getFila().createCell(fila.nextIndex());
                cell17.setCellValue("");
                cell17.setCellStyle(cellStyle);

                Cell cell15 = fila.getFila().createCell(fila.nextIndex());
                cell15.setCellValue("CAJA AGENCIA");
                cell15.setCellStyle(cellStyleTitulo);
            }

            Row encabezados = sheet.createRow(rownum++);

            // Logo
            byte[] bytes;
            try (InputStream inputStream = new FileInputStream(getImagesDir() + LOGO)) {
                bytes = IOUtils.toByteArray(inputStream);
            }
            int pictureIdx = workbook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
            Drawing<?> drawing = sheet.createDrawingPatriarch();
            ClientAnchor anchor = createHelper.createClientAnchor();
            anchor.setCol1(3);
            anchor.setRow1(1);
            Picture pict = drawing.createPicture(anchor, pictureIdx);
            pict.resize(0.6, 4);

            String[] titulos = {
                "No.", "Fecha", "Municipio", "Sector", "Del", "Al",
                "Ingreso", "Egreso", "Saldo", "Forma", "No. Documento", "Observaciones"
            };
            for (String titulo : titulos) {
                Cell celda = encabezados.createCell(headerNum++);
                celda.setCellValue(titulo);
                celda.setCellStyle(headerStyleBlanco);
            }

            int correlativo = 1;
            if (listaCaja != null) {
                for (Cajaagencia reporte : listaCaja) {
                    if (!mapaFilas.containsKey(reporte.getIdcajaagencia())) {
                        Fila fila = new Fila(sheet.createRow(rownum++));
                        mapaFilas.put(reporte.getIdcajaagencia(), fila);

                        Cell cell = fila.getFila().createCell(fila.nextIndex());
                        cell.setCellValue(correlativo++);
                        cell.setCellStyle(cellStyle);

                        Cell cell1 = fila.getFila().createCell(fila.nextIndex());
                        if (reporte.getFechacreacion() != null) {
                            cell1.setCellValue(reporte.getFechacreacion());
                            cell1.setCellStyle(cellStyleFecha);
                        } else {
                            cell1.setCellValue("");
                            cell1.setCellStyle(cellStyle);
                        }

                        Cell cell2 = fila.getFila().createCell(fila.nextIndex());
                        cell2.setCellValue(
                                reporte.getIdsectorpago() != null && reporte.getIdsectorpago().getIdmunicipio() != null
                                ? reporte.getIdsectorpago().getIdmunicipio().getMunicipio()
                                : ""
                        );
                        cell2.setCellStyle(cellStyle);

                        Cell cell3 = fila.getFila().createCell(fila.nextIndex());
                        cell3.setCellValue(
                                reporte.getIdsectorpago() != null ? reporte.getIdsectorpago().getNombre() : ""
                        );
                        cell3.setCellStyle(cellStyle);

                        Cell cell4 = fila.getFila().createCell(fila.nextIndex());
                        cell4.setCellValue(reporte.getCorrelativodel() != null ? reporte.getCorrelativodel().toString() : "");
                        cell4.setCellStyle(cellStyle);

                        Cell cell5 = fila.getFila().createCell(fila.nextIndex());
                        cell5.setCellValue(reporte.getCorrelativoal() != null ? reporte.getCorrelativoal().toString() : "");
                        cell5.setCellStyle(cellStyle);

                        Cell cell6 = fila.getFila().createCell(fila.nextIndex());
                        if (reporte.getIngreso() != null) {
                            cell6.setCellValue(reporte.getIngreso());
                            cell6.setCellStyle(cellStyleNumero);
                        } else {
                            cell6.setCellValue("");
                            cell6.setCellStyle(cellStyle);
                        }

                        Cell cell7 = fila.getFila().createCell(fila.nextIndex());
                        if (reporte.getEgreso() != null) {
                            cell7.setCellValue(reporte.getEgreso());
                            cell7.setCellStyle(cellStyleNumero);
                        } else {
                            cell7.setCellValue("");
                            cell7.setCellStyle(cellStyle);
                        }

                        Cell cell8 = fila.getFila().createCell(fila.nextIndex());
                        if (reporte.getSaldo() != null) {
                            cell8.setCellValue(reporte.getSaldo());
                            cell8.setCellStyle(cellStyleNumero);
                        } else {
                            cell8.setCellValue("");
                            cell8.setCellStyle(cellStyle);
                        }

                        Cell cell9 = fila.getFila().createCell(fila.nextIndex());
                        cell9.setCellValue(reporte.getForma() != null ? reporte.getForma() : "");
                        cell9.setCellStyle(cellStyle);

                        Cell cell10 = fila.getFila().createCell(fila.nextIndex());
                        cell10.setCellValue(reporte.getNodocumento() != null ? reporte.getNodocumento() : "");
                        cell10.setCellStyle(cellStyle);

                        Cell cell11 = fila.getFila().createCell(fila.nextIndex());
                        cell11.setCellValue(reporte.getObservaciones() != null ? reporte.getObservaciones() : "");
                        cell11.setCellStyle(cellStyle);
                    }
                }
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
            String outputFileName = "Reporte_" + sdf.format(new Date()) + ".xlsx";
            String outputReportFile = getOutputDir() + outputFileName;

            try (FileOutputStream out = new FileOutputStream(outputReportFile)) {
                workbook.write(out);
            }

            // Elimina archivos temporales de SXSSFWorkbook
            workbook.dispose();

            InputStream stream = new FileInputStream(outputReportFile);
            return DefaultStreamedContent.builder()
                    .name(outputFileName)
                    .contentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
                    .stream(() -> stream)
                    .build();
        }
    }

    public String getOutputDir() {
        return String.format("%sresources%sreports%sgenerated%s", getRealPath(), getDirSeparator(), getDirSeparator(), getDirSeparator());
    }

    public String getImagesDir() {
        return String.format("%sresources%simages%s", getRealPath(), getDirSeparator(), getDirSeparator());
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
    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public List<Municipio> getListMunicipios() {
        return listMunicipios;
    }

    public void setListMunicipios(List<Municipio> listMunicipios) {
        this.listMunicipios = listMunicipios;
    }

    public Municipio getMunicipioSelected() {
        return municipioSelected;
    }

    public void setMunicipioSelected(Municipio municipioSelected) {
        this.municipioSelected = municipioSelected;
    }

    public Integer getIdSectorPago() {
        return idSectorPago;
    }

    public void setIdSectorPago(Integer idSectorPago) {
        this.idSectorPago = idSectorPago;
    }

    public List<Sectorpago> getListSectorPago() {
        return listSectorPago;
    }

    public void setListSectorPago(List<Sectorpago> listSectorPago) {
        this.listSectorPago = listSectorPago;
    }

}
