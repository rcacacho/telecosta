package tele.costa.nuevo.api.ejb;

import jakarta.ejb.Local;
import java.util.List;
import tele.costa.nuevo.api.entity.Agencia;
import tele.costa.nuevo.api.entity.Configuracionpago;
import tele.costa.nuevo.api.entity.Departamento;
import tele.costa.nuevo.api.entity.Formapago;
import tele.costa.nuevo.api.entity.Municipio;
import tele.costa.nuevo.api.entity.Proveedor;
import tele.costa.nuevo.api.entity.Tipocompra;
import tele.costa.nuevo.api.entity.Tipodocumentocompra;
import tele.costa.nuevo.api.entity.Tipopago;
import tele.costa.nuevo.api.entity.Usuario;


/**
 *
 * @author elfo_
 */
@Local
public interface CatalogoBeanLocal {

    List<Departamento> listDepartamentos();

    List<Municipio> listMunicipioByIdDepartamento(Integer iddepartamento);

    Tipopago findTipoPago(Integer idtipopago);

    Configuracionpago findConfiguracionPago(Integer idconfiguracionpago);

    List<Configuracionpago> ListConfiguracionPago();

    List<Proveedor> listProveedor();

    List<Tipodocumentocompra> listTipoDocumento();

    List<Tipocompra> listTipoCompra();

    List<Formapago> listFormaPago();

    List<Usuario> listaUsuarios();

    //List<Sector> listSector();

    //List<Ruta> listRuta();

    //List<Tipoatencion> listTipoAtencion();

    //List<Sectorpago> listSectorPagoByIdMunicipio(Integer idmunicipio);

    List<Municipio> listMunicipioBySanRafaelSanPableRodeo();

    List<Municipio> listMunicipioByIdMunicipio(Integer idMunicipio);

    List<Municipio> listMunicipioBySanpabloAndSanRafael();

    List<Agencia> listAgencias();

   // Tipocarga findTipoCarga(Integer idtipocarga);

   // Estadocliente findEstadoCliente(Integer idestadocliente);

   // List<Insumos> listInsumos();

    Tipocompra findTipoCompra(Integer idtipocompra);

    Tipodocumentocompra findTipoDocumentoCompra(Integer idtipodocumentocompra);

    Formapago findFormaPago(Integer idformapago);

    //List<Usuariomunicipio> listUsuarioMunicipio(Integer idusuario);

    List<Municipio> listMunicipioByIdMunicipioByList(List<Integer> listIdmunicipio);

   // List<Seriefactura> listSerieFactura();

    //Tipoatencion findTipoAtencion(Integer idtipoatencion);

}
