package telecosta.nuevo.web.usuario;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tele.costa.nuevo.api.ejb.CatalogoBeanLocal;
import tele.costa.nuevo.api.ejb.UsuarioBeanLocal;
import tele.costa.nuevo.api.entity.Municipio;
import tele.costa.nuevo.api.entity.Usuario;
import telecosta.nuevo.web.utils.JsfUtil;
import telecosta.nuevo.web.utils.SesionUsuarioMB;

/**
 *
 * @author elfo_
 */
@Named("registroUsuarioMB")
@ViewScoped
public class RegistroUsuarioMB implements Serializable {

    private static final Logger log = LogManager.getLogger(RegistroUsuarioMB.class);

    @EJB
    private UsuarioBeanLocal usuarioBean;
    @EJB
    private CatalogoBeanLocal catalogoBean;

    private Usuario usuario;
    private List<Municipio> listMunicipios;

    public RegistroUsuarioMB() {
        usuario = new Usuario();
    }

    @PostConstruct
    void cargarDatos() {
        listMunicipios = catalogoBean.listMunicipioByIdDepartamento(1);
    }

    public void saveUsuario() throws IOException {
        usuario.setUsuariocreacion(SesionUsuarioMB.getUserName());
        Usuario response = usuarioBean.findUsuario(usuario.getUsuario());
        if (response != null) {
            JsfUtil.addErrorMessage("El usuario ya existe");
            return;
        }

        String contra = md5(usuario.getPassword());
        usuario.setPassword(contra);
        usuario.setUsuariocreacion(SesionUsuarioMB.getUserName());
        if (usuario.getTipousuario().equals("admin")){
            usuario.setRoot(true);
        }else{
            usuario.setRoot(false);
        }
        
        Usuario responseVerificacion = usuarioBean.saveUsuario(usuario);
        if (responseVerificacion != null) {
            JsfUtil.addSuccessMessage("Usuario registrado exitosamente");
            usuario = null;
            return;
        }
    }

    public void regresar() {
        JsfUtil.redirectTo("/usuario/lista.xhtml");
    }

    public String md5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(input.getBytes());
            BigInteger number = new BigInteger(1, messageDigest);
            String hashtext = number.toString(16);

            while (hashtext.length() < 32) {
                hashtext = "0" + hashtext;
            }
            return hashtext;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    /*Metodos getters y setters*/
    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<Municipio> getListMunicipios() {
        return listMunicipios;
    }

    public void setListMunicipios(List<Municipio> listMunicipios) {
        this.listMunicipios = listMunicipios;
    }

}
