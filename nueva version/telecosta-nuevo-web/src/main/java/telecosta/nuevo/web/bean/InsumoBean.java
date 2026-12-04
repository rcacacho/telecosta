package telecosta.nuevo.web.bean;

import jakarta.annotation.Resource;
import jakarta.ejb.EJBContext;
import jakarta.ejb.Singleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tele.costa.nuevo.api.ejb.InsumoBeanLocal;
import tele.costa.nuevo.api.entity.Bitacorainventario;
import tele.costa.nuevo.api.entity.Insumos;
import tele.costa.nuevo.api.entity.Inventario;


/**
 *
 * @author rcacacho
 */
@Singleton
public class InsumoBean implements InsumoBeanLocal {

    private static final Logger log = LogManager.getLogger(InsumoBean.class);

    @PersistenceContext(unitName = "TeleCostaPU")
    EntityManager em;

    @Resource
    private EJBContext context;

    private void processException(Exception ex) {
        log.error(ex.getMessage(), ex);
    }

    private String getConstraintViolationExceptionAsString(ConstraintViolationException ex) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error de validación:\n");
        for (ConstraintViolation c : ex.getConstraintViolations()) {
            sb.append(String.format("[bean: %s; field: %s; message: %s; value: %s]",
                    c.getRootBeanClass().getName(),
                    c.getPropertyPath().toString(),
                    c.getMessage(), c.getInvalidValue()));
        }
        return sb.toString();
    }

    @Override
    public List<Inventario> listInsumoByFechaInicio(Date fechaInicio) {
        if (fechaInicio == null) {
            return null;
        }

        Calendar c = Calendar.getInstance();
        c.setTime(fechaInicio);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        fechaInicio = c.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.format(fechaInicio);

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.fecha >= :fechaInicio and pa.activo = true ", Inventario.class)
                .setParameter("fechaInicio", fechaInicio)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Inventario> listInsumoByFechaFin(Date fechaFin) {
        if (fechaFin == null) {
            return null;
        }

        Calendar c1 = Calendar.getInstance();
        c1.setTime(fechaFin);
        c1.set(Calendar.HOUR_OF_DAY, 23);
        c1.set(Calendar.MINUTE, 59);
        c1.set(Calendar.SECOND, 59);
        fechaFin = c1.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.format(fechaFin);

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.fecha <= :fechaFin and pa.activo = true ", Inventario.class)
                .setParameter("fechaFin", fechaFin)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Inventario> listInsumoByFechaInicioAndFechaFin(Date fechaInicio, Date fechaFin) {
        if (fechaInicio == null) {
            return null;
        }

        Calendar c = Calendar.getInstance();
        c.setTime(fechaInicio);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        fechaInicio = c.getTime();

        Calendar c1 = Calendar.getInstance();
        c1.setTime(fechaFin);
        c1.set(Calendar.HOUR_OF_DAY, 23);
        c1.set(Calendar.MINUTE, 59);
        c1.set(Calendar.SECOND, 59);
        fechaFin = c1.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.format(fechaInicio);
        sdf.format(fechaFin);

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.fecha >= :fechaInicio and pa.fecha <= :fechaFin and pa.activo = true ", Inventario.class)
                .setParameter("fechaInicio", fechaInicio)
                .setParameter("fechaFin", fechaFin)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Inventario> listInsumoByIdAgencia(Integer idAgencia) {
        if (idAgencia == null) {
            return null;
        }

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.idagencia.idagencia =:idAgencia and pa.activo = true ", Inventario.class)
                .setParameter("idAgencia", idAgencia)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Inventario> listInsumoByFechaInicioAndFechaFinAndIdAgencia(Date fechaInicio, Date fechaFin, Integer idAgencia) {
        if (fechaInicio == null) {
            return null;
        }

        Calendar c = Calendar.getInstance();
        c.setTime(fechaInicio);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        fechaInicio = c.getTime();

        Calendar c1 = Calendar.getInstance();
        c1.setTime(fechaFin);
        c1.set(Calendar.HOUR_OF_DAY, 23);
        c1.set(Calendar.MINUTE, 59);
        c1.set(Calendar.SECOND, 59);
        fechaFin = c1.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.format(fechaInicio);
        sdf.format(fechaFin);

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.fecha >= :fechaInicio and pa.fecha <= :fechaFin and pa.idagencia.idagencia =:idAgencia and pa.activo = true ", Inventario.class)
                .setParameter("fechaInicio", fechaInicio)
                .setParameter("fechaFin", fechaFin)
                .setParameter("idAgencia", idAgencia)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public Insumos saveInsumo(Insumos insumo) {
        try {
            insumo.setActivo(true);
            insumo.setFechacreacion(new Date());
            em.persist(insumo);
            em.flush();
            return (insumo);
        } catch (ConstraintViolationException ex) {
            String validationError = getConstraintViolationExceptionAsString(ex);
            log.error(validationError);
            context.setRollbackOnly();
            return null;
        } catch (Exception ex) {
            processException(ex);
            context.setRollbackOnly();
            return null;
        }
    }

    @Override
    public Insumos updateInsumo(Insumos insumo) {
        try {
            em.merge(insumo);
            em.flush();
            return (insumo);
        } catch (ConstraintViolationException ex) {
            String validationError = getConstraintViolationExceptionAsString(ex);
            log.error(validationError);
            context.setRollbackOnly();
            return null;
        } catch (Exception ex) {
            processException(ex);
            context.setRollbackOnly();
            return null;
        }
    }

    @Override
    public Insumos findInsumoById(Integer idinsumo) {
        if (idinsumo == null) {
            return null;
        }

        List<Insumos> lst = em.createQuery("SELECT pa FROM Insumos pa WHERE pa.idinsumo =:idinsumo and pa.activo = true ", Insumos.class)
                .setParameter("idinsumo", idinsumo)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst.get(0);
    }

    @Override
    public Inventario findInsumoByIdAgenciaAndCodigo(Integer idagencia, String codigo) {
        if (idagencia == null) {
            return null;
        }

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.idagencia.idagencia =:idagencia and pa.idinsumo.codigo =:codigo and pa.activo = true ", Inventario.class)
                .setParameter("idagencia", idagencia)
                .setParameter("codigo", codigo)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst.get(0);
    }

    @Override
    public List<Insumos> listInsumo() {
        List<Insumos> lst = em.createQuery("SELECT pa FROM Insumos pa WHERE pa.activo = true ", Insumos.class)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public Insumos deleteInsumo(Integer idinsumo, String usuario) {
        if (idinsumo == null) {
            context.setRollbackOnly();
            return null;
        }

        try {
            Insumos toUpdate = em.find(Insumos.class, idinsumo);

            toUpdate.setUsuariomodificacion(usuario);
            toUpdate.setFechamodificacion(new Date());
            toUpdate.setActivo(false);
            em.merge(toUpdate);

            return toUpdate;
        } catch (ConstraintViolationException ex) {
            String validationError = getConstraintViolationExceptionAsString(ex);
            log.error(validationError);
            context.setRollbackOnly();
            return null;
        } catch (Exception ex) {
            processException(ex);
            return null;
        }
    }

    @Override
    public Insumos findInsumoByCodigo(String codigo) {
        if (codigo == null) {
            return null;
        }

        List<Insumos> lst = em.createQuery("SELECT pa FROM Insumos pa WHERE pa.codigo =:codigo and pa.activo = true ", Insumos.class)
                .setParameter("codigo", codigo)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst.get(0);
    }

    @Override
    public Inventario saveInventario(Inventario inventario) {
        try {
            inventario.setActivo(true);
            inventario.setFechacreacion(new Date());
            em.persist(inventario);
            em.flush();
            return (inventario);
        } catch (ConstraintViolationException ex) {
            String validationError = getConstraintViolationExceptionAsString(ex);
            log.error(validationError);
            context.setRollbackOnly();
            return null;
        } catch (Exception ex) {
            processException(ex);
            context.setRollbackOnly();
            return null;
        }
    }

    @Override
    public Inventario updateInventario(Inventario inventario) {
        try {
            em.merge(inventario);
            em.flush();
            return (inventario);
        } catch (ConstraintViolationException ex) {
            String validationError = getConstraintViolationExceptionAsString(ex);
            log.error(validationError);
            context.setRollbackOnly();
            return null;
        } catch (Exception ex) {
            processException(ex);
            context.setRollbackOnly();
            return null;
        }
    }

    @Override
    public Inventario findInventarioById(Integer idinventario) {
        if (idinventario == null) {
            return null;
        }

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.idinventario =:idinventario and pa.activo = true ", Inventario.class)
                .setParameter("idinventario", idinventario)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst.get(0);
    }

    @Override
    public List<Inventario> listInsumoByCodigo(String codigo) {
        if (codigo == null) {
            return null;
        }

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.idinsumo.codigo =:codigo and pa.activo = true ", Inventario.class)
                .setParameter("codigo", codigo)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Inventario> listInsumoByIdAgenciaAndCodigo(Integer idAgencia, String codigo) {
        if (idAgencia == null) {
            return null;
        }

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.idagencia.idagencia =:idAgencia and pa.idinsumo.codigo =:codigo and pa.activo = true ", Inventario.class)
                .setParameter("idAgencia", idAgencia)
                .setParameter("codigo", codigo)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public Bitacorainventario saveBitacoraInventario(Bitacorainventario bitacora) {
        try {
            bitacora.setActivo(true);
            bitacora.setFechacreacion(new Date());
            em.persist(bitacora);
            em.flush();
            return (bitacora);
        } catch (ConstraintViolationException ex) {
            String validationError = getConstraintViolationExceptionAsString(ex);
            log.error(validationError);
            context.setRollbackOnly();
            return null;
        } catch (Exception ex) {
            processException(ex);
            context.setRollbackOnly();
            return null;
        }
    }

    @Override
    public List<Bitacorainventario> listBitacoraByDocumento(String documento, Integer idtipocarga) {
        if (idtipocarga == null) {
            return null;
        }

        List<Bitacorainventario> lst = em.createQuery("SELECT pa FROM Bitacorainventario pa WHERE pa.documento =:documento and pa.idtipocarga.idtipocarga =:idtipocarga and pa.activo = true ", Bitacorainventario.class)
                .setParameter("documento", documento)
                .setParameter("idtipocarga", idtipocarga)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Bitacorainventario> listBitacoraByFechaInicio(Date fechaInicio, Integer idtipocarga) {
        if (fechaInicio == null) {
            return null;
        }

        Calendar c = Calendar.getInstance();
        c.setTime(fechaInicio);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        fechaInicio = c.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.format(fechaInicio);

        List<Bitacorainventario> lst = em.createQuery("SELECT pa FROM Bitacorainventario pa WHERE pa.fecha >= :fechaInicio and pa.idtipocarga.idtipocarga =:idtipocarga and pa.activo = true ", Bitacorainventario.class)
                .setParameter("fechaInicio", fechaInicio)
                .setParameter("idtipocarga", idtipocarga)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Bitacorainventario> listBitacoraByFechaFin(Date fechaFin, Integer idtipocarga) {
        if (fechaFin == null) {
            return null;
        }

        Calendar c = Calendar.getInstance();
        c.setTime(fechaFin);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        fechaFin = c.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.format(fechaFin);

        List<Bitacorainventario> lst = em.createQuery("SELECT pa FROM Bitacorainventario pa WHERE pa.fecha <= :fechaFin and pa.idtipocarga.idtipocarga =:idtipocarga and pa.activo = true ", Bitacorainventario.class)
                .setParameter("fechaFin", fechaFin)
                .setParameter("idtipocarga", idtipocarga)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Bitacorainventario> listBitacoraByFechaInicioAndFechaFin(Date fechaInicio, Date fechaFin, Integer idtipocarga) {
        if (fechaFin == null) {
            return null;
        }

        Calendar c = Calendar.getInstance();
        c.setTime(fechaFin);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        fechaFin = c.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.format(fechaFin);

        Calendar c1 = Calendar.getInstance();
        c1.setTime(fechaInicio);
        c1.set(Calendar.HOUR_OF_DAY, 0);
        c1.set(Calendar.MINUTE, 0);
        c1.set(Calendar.SECOND, 0);
        fechaInicio = c1.getTime();

        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf2.format(fechaInicio);

        List<Bitacorainventario> lst = em.createQuery("SELECT pa FROM Bitacorainventario pa WHERE pa.fecha >= :fechaInicio and  pa.fecha <= :fechaFin and pa.idtipocarga.idtipocarga =:idtipocarga and pa.activo = true ", Bitacorainventario.class)
                .setParameter("fechaInicio", fechaInicio)
                .setParameter("fechaFin", fechaFin)
                .setParameter("idtipocarga", idtipocarga)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Bitacorainventario> listBitacoraByInsumo(String insumo, Integer idtipocarga) {
        if (idtipocarga == null) {
            return null;
        }

        List<Bitacorainventario> lst = em.createQuery("SELECT pa FROM Bitacorainventario pa WHERE pa.descripcion =:insumo and pa.idtipocarga.idtipocarga =:idtipocarga and pa.activo = true ", Bitacorainventario.class)
                .setParameter("insumo", insumo)
                .setParameter("idtipocarga", idtipocarga)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Bitacorainventario> listBitacoraByFechaInicioAndFechaFinAndDocumento(Date fechaInicio, Date fechaFin, String documento, Integer idtipocarga) {
        if (fechaFin == null) {
            return null;
        }

        Calendar c = Calendar.getInstance();
        c.setTime(fechaFin);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        fechaFin = c.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.format(fechaFin);

        Calendar c1 = Calendar.getInstance();
        c1.setTime(fechaInicio);
        c1.set(Calendar.HOUR_OF_DAY, 0);
        c1.set(Calendar.MINUTE, 0);
        c1.set(Calendar.SECOND, 0);
        fechaInicio = c1.getTime();

        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf2.format(fechaInicio);

        List<Bitacorainventario> lst = em.createQuery("SELECT pa FROM Bitacorainventario pa WHERE pa.fecha >= :fechaInicio and  pa.fecha <= :fechaFin and pa.documento =:documento and pa.idtipocarga.idtipocarga =:idtipocarga and pa.activo = true ", Bitacorainventario.class)
                .setParameter("fechaInicio", fechaInicio)
                .setParameter("fechaFin", fechaFin)
                .setParameter("documento", documento)
                .setParameter("idtipocarga", idtipocarga)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Bitacorainventario> listBitacoraByFechaInicioAndFechaFinAndInsumo(Date fechaInicio, Date fechaFin, String insumo, Integer idtipocarga) {
        if (fechaFin == null) {
            return null;
        }

        Calendar c = Calendar.getInstance();
        c.setTime(fechaFin);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        fechaFin = c.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.format(fechaFin);

        Calendar c1 = Calendar.getInstance();
        c1.setTime(fechaInicio);
        c1.set(Calendar.HOUR_OF_DAY, 0);
        c1.set(Calendar.MINUTE, 0);
        c1.set(Calendar.SECOND, 0);
        fechaInicio = c1.getTime();

        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf2.format(fechaInicio);

        List<Bitacorainventario> lst = em.createQuery("SELECT pa FROM Bitacorainventario pa WHERE pa.fecha >= :fechaInicio and  pa.fecha <= :fechaFin and pa.descripcion =:insumo and pa.idtipocarga.idtipocarga =:idtipocarga and pa.activo = true ", Bitacorainventario.class)
                .setParameter("fechaInicio", fechaInicio)
                .setParameter("fechaFin", fechaFin)
                .setParameter("insumo", insumo)
                .setParameter("idtipocarga", idtipocarga)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public Inventario deleteInventario(Integer idinventario, String usuario) {
        if (idinventario == null) {
            context.setRollbackOnly();
            return null;
        }

        try {
            Inventario toUpdate = em.find(Inventario.class, idinventario);

            toUpdate.setUsuariomodificacion(usuario);
            toUpdate.setFechamodificacion(new Date());
            toUpdate.setActivo(false);
            em.merge(toUpdate);

            return toUpdate;
        } catch (ConstraintViolationException ex) {
            String validationError = getConstraintViolationExceptionAsString(ex);
            log.error(validationError);
            context.setRollbackOnly();
            return null;
        } catch (Exception ex) {
            processException(ex);
            return null;
        }
    }

    @Override
    public List<Inventario> listInsumoByIdInsumo(Integer idinsumo) {
        if (idinsumo == null) {
            return null;
        }

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.idinsumo.idinsumo =:idinsumo and pa.activo = true ", Inventario.class)
                .setParameter("idinsumo", idinsumo)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Inventario> listInsumoTecnicoByFechaInicioAndFechaFinAndIdAgencia(Date fechaInicio, Date fechaFin, Integer idAgencia) {
        if (fechaInicio == null) {
            return null;
        }

        Calendar c = Calendar.getInstance();
        c.setTime(fechaInicio);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        fechaInicio = c.getTime();

        Calendar c1 = Calendar.getInstance();
        c1.setTime(fechaFin);
        c1.set(Calendar.HOUR_OF_DAY, 23);
        c1.set(Calendar.MINUTE, 59);
        c1.set(Calendar.SECOND, 59);
        fechaFin = c1.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.format(fechaInicio);
        sdf.format(fechaFin);

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.fecha >= :fechaInicio and pa.fecha <= :fechaFin and pa.idagencia.idagencia =:idAgencia and pa.activo = true and pa.responsable is not null", Inventario.class)
                .setParameter("fechaInicio", fechaInicio)
                .setParameter("fechaFin", fechaFin)
                .setParameter("idAgencia", idAgencia)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Inventario> listInsumoTecnicoByCodigo(String codigo) {
        if (codigo == null) {
            return null;
        }

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.idinsumo.codigo =:codigo and pa.activo = true and pa.responsable is not null", Inventario.class)
                .setParameter("codigo", codigo)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Inventario> listInsumoTecnicoByIdAgencia(Integer idAgencia) {
        if (idAgencia == null) {
            return null;
        }

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.idagencia.idagencia =:idAgencia and pa.activo = true and pa.responsable is not null", Inventario.class)
                .setParameter("idAgencia", idAgencia)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Inventario> listInsumoBTecnicoyFechaInicioAndFechaFin(Date fechaInicio, Date fechaFin) {
        if (fechaInicio == null) {
            return null;
        }

        Calendar c = Calendar.getInstance();
        c.setTime(fechaInicio);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        fechaInicio = c.getTime();

        Calendar c1 = Calendar.getInstance();
        c1.setTime(fechaFin);
        c1.set(Calendar.HOUR_OF_DAY, 23);
        c1.set(Calendar.MINUTE, 59);
        c1.set(Calendar.SECOND, 59);
        fechaFin = c1.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.format(fechaInicio);
        sdf.format(fechaFin);

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.fecha >= :fechaInicio and pa.fecha <= :fechaFin and pa.activo = true and pa.responsable is not null", Inventario.class)
                .setParameter("fechaInicio", fechaInicio)
                .setParameter("fechaFin", fechaFin)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Inventario> listInsumoTecnicoByIdAgenciaAndCodigo(Integer idAgencia, String codigo) {
        if (idAgencia == null) {
            return null;
        }

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.idagencia.idagencia =:idAgencia and pa.idinsumo.codigo =:codigo and pa.activo = true and pa.responsable is not null", Inventario.class)
                .setParameter("idAgencia", idAgencia)
                .setParameter("codigo", codigo)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Inventario> listInsumoTecnicoByFechaInicio(Date fechaInicio) {
        if (fechaInicio == null) {
            return null;
        }

        Calendar c = Calendar.getInstance();
        c.setTime(fechaInicio);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        fechaInicio = c.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.format(fechaInicio);

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.fecha >= :fechaInicio and pa.activo = true and pa.responsable is not null", Inventario.class)
                .setParameter("fechaInicio", fechaInicio)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Inventario> listInsumoTecnicoByFechaFin(Date fechaFin) {
        if (fechaFin == null) {
            return null;
        }

        Calendar c1 = Calendar.getInstance();
        c1.setTime(fechaFin);
        c1.set(Calendar.HOUR_OF_DAY, 23);
        c1.set(Calendar.MINUTE, 59);
        c1.set(Calendar.SECOND, 59);
        fechaFin = c1.getTime();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.format(fechaFin);

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.fecha <= :fechaFin and pa.activo = true and pa.responsable is not null", Inventario.class)
                .setParameter("fechaFin", fechaFin)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

    @Override
    public List<Inventario> listInsumoTecnicoByIdInsumo(Integer idinsumo) {
        if (idinsumo == null) {
            return null;
        }

        List<Inventario> lst = em.createQuery("SELECT pa FROM Inventario pa WHERE pa.idinsumo.idinsumo =:idinsumo and pa.activo = true and pa.responsable is not null", Inventario.class)
                .setParameter("idinsumo", idinsumo)
                .getResultList();

        if (lst == null || lst.isEmpty()) {
            return null;
        }
        return lst;
    }

}
