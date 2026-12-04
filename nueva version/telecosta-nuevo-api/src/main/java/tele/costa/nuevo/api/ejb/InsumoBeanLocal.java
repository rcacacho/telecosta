package tele.costa.nuevo.api.ejb;

import jakarta.ejb.Local;
import java.util.Date;
import java.util.List;
import tele.costa.nuevo.api.entity.Bitacorainventario;
import tele.costa.nuevo.api.entity.Insumos;
import tele.costa.nuevo.api.entity.Inventario;


/**
 *
 * @author rcacacho
 */
@Local
public interface InsumoBeanLocal {

    List<Insumos> listInsumo();

    List<Inventario> listInsumoByFechaInicio(Date fechaInicio);

    List<Inventario> listInsumoByFechaFin(Date fechaFin);

    List<Inventario> listInsumoByFechaInicioAndFechaFin(Date fechaInicio, Date fechaFin);

    List<Inventario> listInsumoByIdAgencia(Integer idAgencia);

    List<Inventario> listInsumoByFechaInicioAndFechaFinAndIdAgencia(Date fechaInicio, Date fechaFin, Integer idAgencia);

    Insumos saveInsumo(Insumos insumo);

    Insumos updateInsumo(Insumos insumo);

    Insumos findInsumoById(Integer idinsumo);

    Inventario findInsumoByIdAgenciaAndCodigo(Integer idagencia, String codigo);

    Insumos deleteInsumo(Integer idinsumo, String usuario);

    Insumos findInsumoByCodigo(String codigo);

    Inventario saveInventario(Inventario inventario);

    Inventario updateInventario(Inventario inventario);

    Inventario findInventarioById(Integer idinventario);

    List<Inventario> listInsumoByCodigo(String codigo);

    List<Inventario> listInsumoByIdAgenciaAndCodigo(Integer idAgencia, String codigo);

    Bitacorainventario saveBitacoraInventario(Bitacorainventario bitacora);

    List<Bitacorainventario> listBitacoraByDocumento(String documento, Integer idtipocarga);

    List<Bitacorainventario> listBitacoraByFechaInicio(Date fechaInicio, Integer idtipocarga);

    List<Bitacorainventario> listBitacoraByFechaFin(Date fechaFin, Integer idtipocarga);

    List<Bitacorainventario> listBitacoraByFechaInicioAndFechaFin(Date fechaInicio, Date fechaFin, Integer idtipocarga);

    List<Bitacorainventario> listBitacoraByInsumo(String insumo, Integer idtipocarga);

    List<Bitacorainventario> listBitacoraByFechaInicioAndFechaFinAndDocumento(Date fechaInicio, Date fechaFin, String documento, Integer idtipocarga);

    List<Bitacorainventario> listBitacoraByFechaInicioAndFechaFinAndInsumo(Date fechaInicio, Date fechaFin, String insumo, Integer idtipocarga);

    Inventario deleteInventario(Integer idinventario, String usuario);

    List<Inventario> listInsumoByIdInsumo(Integer idinsumo);

    List<Inventario> listInsumoTecnicoByFechaInicioAndFechaFinAndIdAgencia(Date fechaInicio, Date fechaFin, Integer idAgencia);

    List<Inventario> listInsumoTecnicoByCodigo(String codigo);

    List<Inventario> listInsumoTecnicoByIdAgencia(Integer idAgencia);

    List<Inventario> listInsumoBTecnicoyFechaInicioAndFechaFin(Date fechaInicio, Date fechaFin);

    List<Inventario> listInsumoTecnicoByIdAgenciaAndCodigo(Integer idAgencia, String codigo);

    List<Inventario> listInsumoTecnicoByFechaInicio(Date fechaInicio);

    List<Inventario> listInsumoTecnicoByFechaFin(Date fechaFin);

    List<Inventario> listInsumoTecnicoByIdInsumo(Integer idinsumo);

}
