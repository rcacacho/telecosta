package telecosta.nuevo.web.caja;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tele.costa.nuevo.api.ejb.CajaBeanLocal;
import tele.costa.nuevo.api.ejb.CatalogoBeanLocal;
import tele.costa.nuevo.api.entity.Cajaagencia;
import tele.costa.nuevo.api.entity.Detallepago;
import tele.costa.nuevo.api.entity.Municipio;
import tele.costa.nuevo.api.entity.Sectorpago;
import telecosta.nuevo.web.utils.JsfUtil;
import telecosta.nuevo.web.utils.SesionUsuarioMB;


/**
 *
 * @author rcacacho
 */
@Named("registroCajaMB")
@ViewScoped
public class RegistroCajaMB implements Serializable {

    private static final Logger log = LogManager.getLogger(RegistroCajaMB.class);
   
    @EJB
    private CatalogoBeanLocal catalogoBean;
    @EJB
    private CajaBeanLocal cajaBean;

    private Cajaagencia caja;
    private List<Municipio> listMunicipios;
    private List<Sectorpago> listSectorPago;
    private Municipio municipioSelected;
    private Date fechaInicio;
    private Date fechaFin;
    private List<Detallepago> listDetalle;
    private List<Detallepago> selectedDetallePago;

    public RegistroCajaMB() {
        caja = new Cajaagencia();
    }

    @PostConstruct
    void cargarDatos() {
        listMunicipios = catalogoBean.listMunicipioByIdDepartamento(1);
    }

    public void cargarSector() {
        listSectorPago = catalogoBean.listSectorPagoByIdMunicipio(municipioSelected.getIdmunicipio());
    }

    public void cargarFacturas() {
        if (caja.getIdsectorpago() == null) {
            JsfUtil.addErrorMessage("Debe seleccionar un sector para realizar la busqueda");
            return;
        }

        if (fechaInicio == null) {
            JsfUtil.addErrorMessage("Debe ingresar una fecha inicio");
            return;
        }

        listDetalle = cajaBean.listNoFactura(fechaInicio, fechaFin, caja.getIdsectorpago().getIdsectorpago());
    }

    public void calcularMonto() {
        if (caja.getCorrelativodel() == null) {
            JsfUtil.addErrorMessage("Debe seleccionar un sector para realizar la busqueda");
            return;
        }

        Long det = 0L;
        det = cajaBean.findMontoFacturaSerie(caja.getCorrelativodel(), caja.getCorrelativoal(), caja.getIdsectorpago().getIdsectorpago(), fechaInicio, fechaFin);
        if (det == null) {
            JsfUtil.addErrorMessage("No se encotraron datos con los correlativos");
            return;
        }

        if (det != null || det > 0) {
            caja.setIngreso(det.intValue());
        }
    }

    public void regresar() {
        JsfUtil.redirectTo("/caja/lista.xhtml");
    }

    public void saveCaja() throws IOException {
        if (caja.getIngreso() == null) {
            JsfUtil.addErrorMessage("Debe de calcular un total facturado");
            return;
        }

        if (caja.getIdsectorpago() == null) {
            JsfUtil.addErrorMessage("Debe seleccionar un sector");
            return;
        }

        caja.setUsuariocreacion(SesionUsuarioMB.getUserName());
        Cajaagencia responseVerificacion = cajaBean.saveCaja(caja);
        if (responseVerificacion != null) {
            JsfUtil.addSuccessMessage("Caja registrada exitosamente");
        } else {
            JsfUtil.addErrorMessage("Ocurrio un error verificar datos");
        }
        caja = new Cajaagencia();
        listDetalle = new ArrayList<>();
        listSectorPago = new ArrayList<>();
        listMunicipios = new ArrayList<>();
        fechaFin = null;
        fechaInicio = null;
    }

    public void limpiarCampos() {
        fechaInicio = null;
        fechaFin = null;
        municipioSelected = null;
        caja.setIdsectorpago(null);
        listDetalle = null;
    }

    /*Metodos getters y setters*/
    public Cajaagencia getCaja() {
        return caja;
    }

    public void setCaja(Cajaagencia caja) {
        this.caja = caja;
    }

    public List<Municipio> getListMunicipios() {
        return listMunicipios;
    }

    public void setListMunicipios(List<Municipio> listMunicipios) {
        this.listMunicipios = listMunicipios;
    }

    public List<Sectorpago> getListSectorPago() {
        return listSectorPago;
    }

    public void setListSectorPago(List<Sectorpago> listSectorPago) {
        this.listSectorPago = listSectorPago;
    }

    public Municipio getMunicipioSelected() {
        return municipioSelected;
    }

    public void setMunicipioSelected(Municipio municipioSelected) {
        this.municipioSelected = municipioSelected;
    }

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

    public List<Detallepago> getListDetalle() {
        return listDetalle;
    }

    public void setListDetalle(List<Detallepago> listDetalle) {
        this.listDetalle = listDetalle;
    }

    public List<Detallepago> getSelectedDetallePago() {
        return selectedDetallePago;
    }

    public void setSelectedDetallePago(List<Detallepago> selectedDetallePago) {
        this.selectedDetallePago = selectedDetallePago;
    }

}
