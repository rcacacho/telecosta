package telecosta.nuevo.web.bodega.compras;

import jakarta.ejb.EJB;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.servlet.ServletContext;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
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
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;
import tele.costa.nuevo.api.ejb.ComprasBeanLocal;
import tele.costa.nuevo.api.entity.Compra;

/**
 *
 * @author elfo_
 */
@Named("reporteCompraBodegaMB")
@ViewScoped
public class ReporteCompraBodegaMB implements Serializable {

    @EJB
    private ComprasBeanLocal compraBean;

    private Date fechaIncio;
    private Date fechaFin;
    private final String LOGO = "logo.jpeg";
    private String realPath;
    private String dirSeparator;
    private static final String CONTENT_TYPE_XLSX
            = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";

    public StreamedContent imprimirExcelCompra() throws IOException {
        List<Compra> listaCompras = compraBean.listCompraBodegaByFechaInicioFechaFin(fechaIncio, fechaFin);

        SXSSFWorkbook workbook = new SXSSFWorkbook(1000);
        try {
            Sheet sheet = workbook.createSheet("REPORTE_COMPRAS");

            int[] anchos = {900, 9000, 9000, 8000, 7000, 5000, 5000, 7000, 5000, 5000, 12000};
            for (int i = 0; i < anchos.length; i++) {
                sheet.setColumnWidth(i, anchos[i]);
            }

            // ---------------- Estilos ----------------
            // Antes: new XSSFColor(java.awt.Color)      -> ahora: new XSSFColor(byte[], null)
            // Antes: XSSFCellStyle.SOLID_FOREGROUND     -> ahora: FillPatternType.SOLID_FOREGROUND
            // Antes: font.setBoldweight(BOLDWEIGHT_BOLD)-> ahora: font.setBold(true)
            // Antes: CellStyle.ALIGN_LEFT               -> ahora: HorizontalAlignment.LEFT
            // Estilo azul (en el código original se creaba pero nunca se aplicaba;
            // por eso se deja disponible sin usar. Ver nota al final.)
            XSSFCellStyle headerStyleAzul = (XSSFCellStyle) workbook.createCellStyle();
            headerStyleAzul.setFillForegroundColor(rgb(0, 56, 123));
            headerStyleAzul.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            // Encabezados de columna: igual que antes (sin relleno visible)
            CellStyle headerStyle = workbook.createCellStyle();

            // Celdas normales
            CellStyle cellStyle = workbook.createCellStyle();

            // Título: Arial 14 negrita, alineado a la izquierda
            Font fontTitulo = workbook.createFont();
            fontTitulo.setBold(true);
            fontTitulo.setFontName("Arial");
            fontTitulo.setFontHeightInPoints((short) 14);
            CellStyle cellStyleTitulo = workbook.createCellStyle();
            cellStyleTitulo.setFont(fontTitulo);
            cellStyleTitulo.setAlignment(HorizontalAlignment.LEFT);

            // Números
            DataFormat df = workbook.createDataFormat();
            CellStyle cellStyleNumero = workbook.createCellStyle();
            cellStyleNumero.setDataFormat(df.getFormat("###,###,##0.00"));

            // Fechas
            CellStyle cellStyleFecha = workbook.createCellStyle();
            cellStyleFecha.setDataFormat(df.getFormat("dd/mm/yyyy"));

            // ---------------- Filas de título ----------------
            int rownum = 0;
            for (int i = 0; i < 3; i++) {
                Row fila = sheet.createRow(rownum++);
                celda(fila, 0, "", cellStyle);
            }

            Row filaTitulo1 = sheet.createRow(rownum++);
            celda(filaTitulo1, 0, "", cellStyle);
            celda(filaTitulo1, 1, "", cellStyle);
            celda(filaTitulo1, 2, "TELECOSTA", cellStyleTitulo);

            Row filaTitulo2 = sheet.createRow(rownum++);
            celda(filaTitulo2, 0, "", cellStyle);
            celda(filaTitulo2, 1, "", cellStyle);
            celda(filaTitulo2, 2, "COMPRAS BODEGA", cellStyleTitulo);

            // ---------------- Logo ----------------
            byte[] logo = Files.readAllBytes(Paths.get(getImagesDir() + LOGO));
            int pictureIdx = workbook.addPicture(logo, Workbook.PICTURE_TYPE_PNG);
            CreationHelper helper = workbook.getCreationHelper();
            Drawing<?> drawing = sheet.createDrawingPatriarch();
            ClientAnchor anchor = helper.createClientAnchor();
            anchor.setCol1(3);
            anchor.setRow1(1);
            Picture pict = drawing.createPicture(anchor, pictureIdx);
            pict.resize(0.6, 4);

            // ---------------- Encabezados ----------------
            String[] titulos = {"No.", "Tipo de Documento", "Proveedor", "Descripción", "No. Documento",
                "Fecha Compra", "Monto Compra", "Cantidad", "Total"};
            Row encabezados = sheet.createRow(rownum++);
            for (int i = 0; i < titulos.length; i++) {
                celda(encabezados, i, titulos[i], headerStyle);
            }

            // ---------------- Detalle ----------------
            Set<Integer> comprasAgregadas = new HashSet<>();
            int correlativo = 1;

            if (listaCompras != null) {
                for (Compra reporte : listaCompras) {
                    if (!comprasAgregadas.add(reporte.getIdcompra())) {
                        continue; // compra repetida
                    }
                    Row fila = sheet.createRow(rownum++);
                    int col = 0;

                    celda(fila, col++, correlativo++, cellStyle);
                    celda(fila, col++, reporte.getIdtipocompra() != null ? reporte.getIdtipocompra().getTipo() : "", cellStyle);
                    celda(fila, col++, reporte.getIdproveedor() != null ? reporte.getIdproveedor().getNombre() : "", cellStyle);
                    celda(fila, col++, reporte.getDescripcion(), cellStyle);
                    celda(fila, col++, reporte.getNodocumento(), cellStyleNumero);
                    celda(fila, col++, reporte.getFechacompra(), cellStyleFecha);
                    celda(fila, col++, siNoCero(reporte.getMontocompra()), cellStyleNumero);
                    celda(fila, col++, reporte.getCantidad(), cellStyle);
                    celda(fila, col++, siNoCero(reporte.getTotal()), cellStyleNumero);
                }
            }

            // ---------------- Salida en memoria ----------------
            // Antes se escribía a un archivo en getOutputDir() que nunca se borraba
            // (y el FileInputStream nunca se cerraba). Ahora se genera en memoria.
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            workbook.write(out);
            final byte[] contenido = out.toByteArray();

            String nombreArchivo = "Reporte_" + new SimpleDateFormat("yyyyMMdd").format(new Date()) + ".xlsx";

            return DefaultStreamedContent.builder()
                    .name(nombreArchivo)
                    .contentType(CONTENT_TYPE_XLSX)
                    .contentLength((long) contenido.length)
                    .stream(() -> new ByteArrayInputStream(contenido))
                    .build();

        } finally {
            workbook.dispose(); // borra los archivos temporales de SXSSF
            workbook.close();
        }
    }

// ---------------- Helpers ----------------
    /**
     * Crea una celda con el valor correcto según su tipo; null -> celda vacía.
     */
    private static Cell celda(Row fila, int columna, Object valor, CellStyle estilo) {
        Cell cell = fila.createCell(columna);
        if (valor == null) {
            cell.setBlank();
        } else if (valor instanceof Number) {
            cell.setCellValue(((Number) valor).doubleValue());
        } else if (valor instanceof Date) {
            cell.setCellValue((Date) valor);
        } else if (valor instanceof java.time.LocalDate) {
            cell.setCellValue((java.time.LocalDate) valor);
        } else if (valor instanceof java.time.LocalDateTime) {
            cell.setCellValue((java.time.LocalDateTime) valor);
        } else {
            cell.setCellValue(valor.toString());
        }
        cell.setCellStyle(estilo);
        return cell;
    }

    /**
     * Mantiene la regla original: un monto 0 se muestra como celda vacía.
     */
    private static Number siNoCero(Number valor) {
        return (valor == null || valor.doubleValue() == 0) ? null : valor;
    }

    /**
     * Color RGB para POI 5/6 (reemplaza new XSSFColor(java.awt.Color)).
     */
    private static XSSFColor rgb(int r, int g, int b) {
        return new XSSFColor(new byte[]{(byte) r, (byte) g, (byte) b}, null);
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
