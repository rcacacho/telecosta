package telecosta.nuevo.web.compra;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tele.costa.nuevo.api.ejb.ComprasBeanLocal;
import tele.costa.nuevo.api.entity.Compra;
import telecosta.nuevo.web.utils.JsfUtil;


/**
 *
 * @author rcacacho
 */
@Named("detalleCompraMB")
@ViewScoped
public class DetalleCompraMB implements Serializable {

    private static final Logger log = LogManager.getLogger(DetalleCompraMB.class);

    @EJB
    private ComprasBeanLocal compraBean;

    private Integer idCompra;
    private Compra compra;

    public void cargarDatos() {
        compra = compraBean.findCompraById(idCompra);
    }

    public void regresar() {
        JsfUtil.redirectTo("/compras/lista.xhtml");
    }

    public void editar() {
        JsfUtil.redirectTo("/compras/editar.xhtml?idcompra=" + idCompra);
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

}
