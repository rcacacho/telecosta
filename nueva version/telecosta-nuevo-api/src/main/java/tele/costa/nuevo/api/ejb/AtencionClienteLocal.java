package tele.costa.nuevo.api.ejb;

import jakarta.ejb.Local;
import java.util.Date;
import java.util.List;
import tele.costa.nuevo.api.dto.ReporteAtencionDto;
import tele.costa.nuevo.api.entity.Atencion;
import tele.costa.nuevo.api.entity.Detalleatencion;


/**
 *
 * @author rcacacho
 */
@Local
public interface AtencionClienteLocal {

    List<Atencion> listAtenciones();

    Atencion saveAtencion(Atencion atencion);

    Atencion updateAtencion(Atencion atencion);

    List<Atencion> listAtencionByIdMunicipio(Integer idmunicipio);

    List<Atencion> listAtencionByMunicipio();

    Atencion findAtencionById(Integer idatencion);

    List<Atencion> listAtencionByFechas(Date fechainicio, Date fechafin);

    List<Atencion> listAtencionByFechaInicio(Date fechainicio);

    List<Atencion> listAtencionByFechaFin(Date fechafin);

    List<Atencion> listAtencionByFechasAndRuta(Date fechainicio, Date fechafin, Integer idruta);

    List<Atencion> listAtencionByRuta(Integer idruta);

    Detalleatencion saveDetalleAtencion(Detalleatencion detalle);

    List<Detalleatencion> listDetalleAtencioByIdAtencion(Integer idatencion);

    List<ReporteAtencionDto> listAtencionFechas(Date fechainicio, Date fechafin);

    List<ReporteAtencionDto> listAtencionByIdRuta(Integer idRuta);

    List<Atencion> listAtencionByMunicipioByInMunucipioSanPabloRodeoSanRafael();
    
    List<ReporteAtencionDto> listAtencionByIdTipoAtencion(Integer idatencion);

}
