package telecosta.nuevo.web.caja;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tele.costa.nuevo.api.ejb.CajaBeanLocal;
import tele.costa.nuevo.api.entity.Cajaagencia;
import telecosta.nuevo.web.utils.JsfUtil;


/**
 *
 * @author rcacacho
 */
@Named("detalleCajaMB")
@ViewScoped
public class DetalleCajaMB implements Serializable {

    private static final Logger log = LogManager.getLogger(DetalleCajaMB.class);

    @EJB
    private CajaBeanLocal cajaBean;

    private Integer idcajaagencia;
    private Cajaagencia caja;
    
      public void cargarDatos() {
        caja = cajaBean.findCajaByIdCaja(idcajaagencia);
    }

    public void regresar() {
        JsfUtil.redirectTo("/caja/lista.xhtml");
    }

    /*Metodos getters y setters*/
    public Integer getIdcajaagencia() {
        return idcajaagencia;
    }

    public void setIdcajaagencia(Integer idcajaagencia) {
        this.idcajaagencia = idcajaagencia;
    }

    public Cajaagencia getCaja() {
        return caja;
    }

    public void setCaja(Cajaagencia caja) {
        this.caja = caja;
    }

}
