package tele.costa.nuevo.api.ejb;

import jakarta.ejb.Local;
import java.util.List;
import tele.costa.nuevo.api.entity.Agencia;
import tele.costa.nuevo.api.entity.Configuracionpago;
import tele.costa.nuevo.api.entity.Departamento;
import tele.costa.nuevo.api.entity.Estadocliente;
import tele.costa.nuevo.api.entity.Formapago;
import tele.costa.nuevo.api.entity.Insumos;
import tele.costa.nuevo.api.entity.Municipio;
import tele.costa.nuevo.api.entity.Proveedor;
import tele.costa.nuevo.api.entity.Ruta;
import tele.costa.nuevo.api.entity.Sector;
import tele.costa.nuevo.api.entity.Sectorpago;
import tele.costa.nuevo.api.entity.Seriefactura;
import tele.costa.nuevo.api.entity.Tipoatencion;
import tele.costa.nuevo.api.entity.Tipocarga;
import tele.costa.nuevo.api.entity.Tipocompra;
import tele.costa.nuevo.api.entity.Tipodocumentocompra;
import tele.costa.nuevo.api.entity.Tipopago;
import tele.costa.nuevo.api.entity.Usuario;
import tele.costa.nuevo.api.entity.Usuariomunicipio;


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

    List<Sector> listSector();

    List<Ruta> listRuta();

    List<Tipoatencion> listTipoAtencion();

    List<Sectorpago> listSectorPagoByIdMunicipio(Integer idmunicipio);

    List<Municipio> listMunicipioBySanRafaelSanPableRodeo();

    List<Municipio> listMunicipioByIdMunicipio(Integer idMunicipio);

    List<Municipio> listMunicipioBySanpabloAndSanRafael();

    List<Agencia> listAgencias();

    Tipocarga findTipoCarga(Integer idtipocarga);

    Estadocliente findEstadoCliente(Integer idestadocliente);

    List<Insumos> listInsumos();

    Tipocompra findTipoCompra(Integer idtipocompra);

    Tipodocumentocompra findTipoDocumentoCompra(Integer idtipodocumentocompra);

    Formapago findFormaPago(Integer idformapago);

    List<Usuariomunicipio> listUsuarioMunicipio(Integer idusuario);

    List<Municipio> listMunicipioByIdMunicipioByList(List<Integer> listIdmunicipio);

    List<Seriefactura> listSerieFactura();

    Tipoatencion findTipoAtencion(Integer idtipoatencion);

}
