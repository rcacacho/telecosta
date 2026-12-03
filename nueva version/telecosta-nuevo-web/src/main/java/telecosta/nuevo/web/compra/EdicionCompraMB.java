package telecosta.nuevo.web.compra;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.IOException;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tele.costa.nuevo.api.ejb.CatalogoBeanLocal;
import tele.costa.nuevo.api.ejb.ComprasBeanLocal;
import tele.costa.nuevo.api.entity.Compra;
import tele.costa.nuevo.api.entity.Formapago;
import tele.costa.nuevo.api.entity.Proveedor;
import tele.costa.nuevo.api.entity.Tipocompra;
import tele.costa.nuevo.api.entity.Tipodocumentocompra;
import telecosta.nuevo.web.utils.JsfUtil;
import telecosta.nuevo.web.utils.SesionUsuarioMB;


/**
 *
 * @author rcacacho
 */
@Named("edicionCompraMB")
@ViewScoped
public class EdicionCompraMB implements Serializable {

    private static final Logger log = LogManager.getLogger(DetalleCompraMB.class);

    @EJB
    private ComprasBeanLocal compraBean;
    @EJB
    private CatalogoBeanLocal catalogoBean;

    private Integer idCompra;
    private Compra compra;
    private List<Proveedor> listProveedor;
    private List<Tipodocumentocompra> listTipoDocumento;
    private List<Tipocompra> listTipoCompra;
    private List<Formapago> listFormaPago;
    private String bienoServicio;

    public void cargarDatos() {
        compra = compraBean.findCompraById(idCompra);
        bienoServicio = compra.getBienoservicio();
        listProveedor = catalogoBean.listProveedor();
        listTipoCompra = catalogoBean.listTipoCompra();
        listTipoDocumento = catalogoBean.listTipoDocumento();
        listFormaPago = catalogoBean.listFormaPago();
    }

    public void regresar() {
        JsfUtil.redirectTo("/compras/detalle.xhtml?idcompra=" + idCompra);
    }

    public void actualizarCompra() throws IOException {
        compra.setUsuariomodificacion(SesionUsuarioMB.getUserName());
        compra.setFechamodificacion(new Date());
        compra.setBienoservicio(bienoServicio);
        Compra responseVerificacion = compraBean.updateCompra(compra);
        if (responseVerificacion != null) {
            JsfUtil.addSuccessMessage("Compra actualizada exitosamente");
            JsfUtil.redirectTo("/compras/detalle.xhtml?idcompra=" + compra.getIdcompra());
        } else {
            JsfUtil.addErrorMessage("Ocurrio un error verificar datos");
        }
    }

    /*Metodos getters y setters*/
    public Integer getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(Integer idCompra) {
        this.idCompra = idCompra;
    }

    public Compra getCompra() {
        return compra;
    }

    public void setCompra(Compra compra) {
        this.compra = compra;
    }

    public List<Proveedor> getListProveedor() {
        return listProveedor;
    }

    public void setListProveedor(List<Proveedor> listProveedor) {
        this.listProveedor = listProveedor;
    }

    public List<Tipodocumentocompra> getListTipoDocumento() {
        return listTipoDocumento;
    }

    public void setListTipoDocumento(List<Tipodocumentocompra> listTipoDocumento) {
        this.listTipoDocumento = listTipoDocumento;
    }

    public List<Tipocompra> getListTipoCompra() {
        return listTipoCompra;
    }

    public void setListTipoCompra(List<Tipocompra> listTipoCompra) {
        this.listTipoCompra = listTipoCompra;
    }

    public List<Formapago> getListFormaPago() {
        return listFormaPago;
    }

    public void setListFormaPago(List<Formapago> listFormaPago) {
        this.listFormaPago = listFormaPago;
    }

    public String getBienoServicio() {
        return bienoServicio;
    }

    public void setBienoServicio(String bienoServicio) {
        this.bienoServicio = bienoServicio;
    }

}
