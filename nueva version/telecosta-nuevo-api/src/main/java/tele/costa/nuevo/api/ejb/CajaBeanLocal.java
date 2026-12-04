package tele.costa.nuevo.api.ejb;

import jakarta.ejb.Local;
import java.util.Date;
import java.util.List;
import tele.costa.nuevo.api.dto.CobradorDto;
import tele.costa.nuevo.api.entity.Cajaagencia;
import tele.costa.nuevo.api.entity.Detallepago;

/**
 *
 * @author rcacacho
 */
@Local
public interface CajaBeanLocal {

    List<Cajaagencia> listCajaAgencia();

    Cajaagencia saveCaja(Cajaagencia caja);

    Cajaagencia updateCaja(Cajaagencia atencion);

    Cajaagencia findCajaByIdCaja(Integer idcajaagencia);

    List<Cajaagencia> listCajaByFechaInicio(Date fechaIncio);

    List<Cajaagencia> listCajaByFechaFin(Date fechaFin);

    List<Cajaagencia> listCajaByFechas(Date fechaIncio, Date fechaFin);

    List<Cajaagencia> listCajaByFechaInicioAndSector(Date fechaIncio, Integer idSector);

    List<Cajaagencia> listCajaByFechaFinAndSector(Date fechaFin, Integer idSector);

    List<Cajaagencia> listCajaByFechasAndSector(Date fechaIncio, Date fechaFin, Integer idSector);

    List<Cajaagencia> listCajaBySector(Integer idSector);
    
    List<Detallepago> listNoFactura(Date fechaInicio, Date fechaFin, Integer idsectorpago);

    Long findMontoFacturaSerie(Integer inicio, Integer fin, Integer idsectorpago, Date fechaInicio, Date fechaFin);

    List<CobradorDto> listClientesByIdSectorFactura(Integer idsectorfactura, Date fechainicio, Date fechafin);
}
