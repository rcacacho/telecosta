package telecosta.nuevo.web.usuario;

import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.IOException;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.primefaces.PrimeFaces;
import tele.costa.nuevo.api.ejb.CatalogoBeanLocal;
import tele.costa.nuevo.api.ejb.UsuarioBeanLocal;
import tele.costa.nuevo.api.entity.Municipio;
import tele.costa.nuevo.api.entity.Usuario;
import tele.costa.nuevo.api.entity.Usuariomunicipio;
import telecosta.nuevo.web.utils.JsfUtil;
import telecosta.nuevo.web.utils.PasswordHashUtil;
import telecosta.nuevo.web.utils.SesionUsuarioMB;


/**
 *
 * @author rcacacho
 */
@Named("listaColaboradoresMB")
@ViewScoped
public class ListaColaboradoresMB implements Serializable {

    private static final org.apache.logging.log4j.Logger log = LogManager.getLogger(ListaColaboradoresMB.class);

    @EJB
    private UsuarioBeanLocal usuarioBeanLocal;
    @EJB
    private CatalogoBeanLocal catalogoBeanLocal;

    private List<Usuario> listUsuario;
    private Usuario selectedUsuario;
    private Usuario usuarioAsignacion;
    private List<Municipio> listMunicipio;
    private Municipio municipioAsignacion;
    private List<Usuariomunicipio> listUsuarioMunicipio;

    public ListaColaboradoresMB() {
    }

    public void cargarDatos() {
        listUsuario = usuarioBeanLocal.listaUsuarios();
    }

    public void linkRegistro() {
        JsfUtil.redirectTo("/usuario/registro.xhtml");
    }

    public void detalle(Integer id) {
        JsfUtil.redirectTo("/usuario/detalle.xhtml?idusuario=" + id);
    }

    public void reinicioPassword(Usuario usu) {
        selectedUsuario = usu;
        PrimeFaces.current().executeScript("PF('dlgReinicio').show()");
    }

    public void reinicioUsuario() throws IOException {
        String contra = PasswordHashUtil.md5Hex(selectedUsuario.getPassword());
        selectedUsuario.setPassword(contra);
        selectedUsuario.setUsuariomodificacion(SesionUsuarioMB.getUserName());
        Usuario responseVerificacion = usuarioBeanLocal.reinicioPassword(selectedUsuario);
        if (responseVerificacion != null) {
            JsfUtil.addSuccessMessage("Se reinicio la contraseña exitosamente");
            selectedUsuario = null;
            return;
        }
    }

    public void cerrarDialog() {
        selectedUsuario = null;
        PrimeFaces.current().executeScript("PF('dlgReinicio').hide()");
    }

    public void eliminarUsuario(Usuario us) throws IOException {
        us.setFechamodificacion(new Date());
        us.setUsuariomodificacion(SesionUsuarioMB.getUserName());
        us.setActivo(false);
        Usuario response = usuarioBeanLocal.updateUsuario(us);
        if (response != null) {
            JsfUtil.addSuccessMessage("Usuario eliminado exitosamente");
        } else {
            JsfUtil.addErrorMessage("Ocurrio un error al eliminar el usuario");
        }

        cargarDatos();
    }

    public void asignarMunicipio(Usuario id) {
        usuarioAsignacion = id;
        listMunicipio = catalogoBeanLocal.listMunicipioByIdDepartamento(1);
        cargarUsuarioMunicipio(id);
        PrimeFaces.current().executeScript("PF('dlgAsignacion').show()");
    }

    public void eliminarMunicipio(Usuariomunicipio mun) throws IOException {
        mun.setFechaeliminacion(new Date());
        mun.setUsuarioeliminacion(SesionUsuarioMB.getUserName());
        mun.setActivo(false);
        Usuariomunicipio response = usuarioBeanLocal.updateUsuarioMunicipio(mun);
        if (response != null) {
            JsfUtil.addSuccessMessage("municipio eliminado exitosamente");
        } else {
            JsfUtil.addErrorMessage("Ocurrio un error al eliminar el municipio");
        }

        cargarUsuarioMunicipio(mun.getIdusuario());
    }

    public void cargarUsuarioMunicipio(Usuario id) {
        listUsuarioMunicipio = usuarioBeanLocal.listUsuarioMunicipio(id.getIdusuario());
    }

    public void cerrarDialogMuncipio() {
        usuarioAsignacion = null;
        PrimeFaces.current().executeScript("PF('dlgAsignacion').hide()");
    }

    public void guardarMunicipio() throws IOException {
        if (municipioAsignacion == null) {
            JsfUtil.addErrorMessage("Debe seleccionar un municipio");
            return;
        }

        Usuariomunicipio mun = new Usuariomunicipio();
        mun.setIdusuario(usuarioAsignacion);
        mun.setIdmunicipio(municipioAsignacion);
        mun.setUsuariocreacion(SesionUsuarioMB.getUserName());
        Usuariomunicipio response = usuarioBeanLocal.saveUsuarioMunicipio(mun);
        if (response != null) {
            JsfUtil.addSuccessMessage("municipio registrado exitosamente");
        } else {
            JsfUtil.addErrorMessage("Ocurrio un error al registrar el municipio");
        }

        cargarUsuarioMunicipio(usuarioAsignacion);
    }

    /*Metodos getters y setteres*/
    public List<Usuario> getListUsuario() {
        return listUsuario;
    }

    public void setListUsuario(List<Usuario> listUsuario) {
        this.listUsuario = listUsuario;
    }

    public Usuario getSelectedUsuario() {
        return selectedUsuario;
    }

    public void setSelectedUsuario(Usuario selectedUsuario) {
        this.selectedUsuario = selectedUsuario;
    }

    public Usuario getUsuarioAsignacion() {
        return usuarioAsignacion;
    }

    public void setUsuarioAsignacion(Usuario usuarioAsignacion) {
        this.usuarioAsignacion = usuarioAsignacion;
    }

    public List<Municipio> getListMunicipio() {
        return listMunicipio;
    }

    public void setListMunicipio(List<Municipio> listMunicipio) {
        this.listMunicipio = listMunicipio;
    }

    public Municipio getMunicipioAsignacion() {
        return municipioAsignacion;
    }

    public void setMunicipioAsignacion(Municipio municipioAsignacion) {
        this.municipioAsignacion = municipioAsignacion;
    }

    public List<Usuariomunicipio> getListUsuarioMunicipio() {
        return listUsuarioMunicipio;
    }

    public void setListUsuarioMunicipio(List<Usuariomunicipio> listUsuarioMunicipio) {
        this.listUsuarioMunicipio = listUsuarioMunicipio;
    }

}
