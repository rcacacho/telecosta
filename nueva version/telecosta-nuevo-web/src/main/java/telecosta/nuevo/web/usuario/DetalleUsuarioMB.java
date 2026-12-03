package telecosta.nuevo.web.usuario;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tele.costa.nuevo.api.ejb.UsuarioBeanLocal;
import tele.costa.nuevo.api.entity.Usuario;
import telecosta.nuevo.web.utils.JsfUtil;

/**
 *
 * @author elfo_
 */
@Named("detalleUsuarioMB")
@ViewScoped
public class DetalleUsuarioMB implements Serializable {
    
    private static final Logger log = LogManager.getLogger(DetalleUsuarioMB.class);

    @EJB
    private UsuarioBeanLocal usuarioBean;

    private Integer idusuario;
    private Usuario usuario;

    public void cargarDatos() {
        usuario = usuarioBean.findUsuario(idusuario);
    }

    public void regresar() {
        JsfUtil.redirectTo("/usuario/lista.xhtml");
    }
    
    /*Metodos getters y setteres*/
    public Integer getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(Integer idusuario) {
        this.idusuario = idusuario;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    
}
