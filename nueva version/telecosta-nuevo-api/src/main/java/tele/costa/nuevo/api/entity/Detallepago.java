package tele.costa.nuevo.api.entity;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author rcacacho
 */
@Entity
@Table(name = "detallepago")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Detallepago.findAll", query = "SELECT d FROM Detallepago d"),
    @NamedQuery(name = "Detallepago.findByIddetallepago", query = "SELECT d FROM Detallepago d WHERE d.iddetallepago = :iddetallepago"),
    @NamedQuery(name = "Detallepago.findBySerie", query = "SELECT d FROM Detallepago d WHERE d.serie = :serie"),
    @NamedQuery(name = "Detallepago.findByNofactura", query = "SELECT d FROM Detallepago d WHERE d.nofactura = :nofactura"),
    @NamedQuery(name = "Detallepago.findByFechapago", query = "SELECT d FROM Detallepago d WHERE d.fechapago = :fechapago"),
    @NamedQuery(name = "Detallepago.findByMontocobrado", query = "SELECT d FROM Detallepago d WHERE d.montocobrado = :montocobrado"),
    @NamedQuery(name = "Detallepago.findByMontopagado", query = "SELECT d FROM Detallepago d WHERE d.montopagado = :montopagado"),
    @NamedQuery(name = "Detallepago.findByTotal", query = "SELECT d FROM Detallepago d WHERE d.total = :total"),
    @NamedQuery(name = "Detallepago.findByFechacreacion", query = "SELECT d FROM Detallepago d WHERE d.fechacreacion = :fechacreacion"),
    @NamedQuery(name = "Detallepago.findByUsuariocreacion", query = "SELECT d FROM Detallepago d WHERE d.usuariocreacion = :usuariocreacion"),
    @NamedQuery(name = "Detallepago.findByFechamodificacion", query = "SELECT d FROM Detallepago d WHERE d.fechamodificacion = :fechamodificacion"),
    @NamedQuery(name = "Detallepago.findByUsuariomodificacion", query = "SELECT d FROM Detallepago d WHERE d.usuariomodificacion = :usuariomodificacion"),
    @NamedQuery(name = "Detallepago.findByActivo", query = "SELECT d FROM Detallepago d WHERE d.activo = :activo")})
public class Detallepago implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "iddetallepago")
    private Integer iddetallepago;

    @Size(max = 100)
    @Column(name = "serie")
    private String serie;

    @Column(name = "nofactura")
    private Integer nofactura;

    @Column(name = "fechapago")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechapago;

    @Column(name = "montocobrado")
    private Integer montocobrado;

    @Column(name = "montopagado")
    private Integer montopagado;

    @Column(name = "total")
    private Integer total;

    @Basic(optional = false)
    @NotNull
    @Column(name = "fechacreacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechacreacion;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "usuariocreacion")
    private String usuariocreacion;

    @Column(name = "fechamodificacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechamodificacion;

    @Size(max = 50)
    @Column(name = "usuariomodificacion")
    private String usuariomodificacion;

    @Column(name = "fechaeliminacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaeliminacion;

    @Size(max = 50)
    @Column(name = "usuarioeliminacion")
    private String usuarioeliminacion;

    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;

    @JoinColumn(name = "idformapago", referencedColumnName = "idformapago")
    @ManyToOne(fetch = FetchType.LAZY)
    private Formapago idformapago;

    @JoinColumn(name = "idpago", referencedColumnName = "idpago")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Pago idpago;

    @JoinColumn(name = "idcobro", referencedColumnName = "idcobro")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Cobro idcobro;

    @JoinColumn(name = "idseriefactura", referencedColumnName = "idseriefactura")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Seriefactura idseriefactura;

    public Detallepago() {
    }

    public Detallepago(Integer iddetallepago) {
        this.iddetallepago = iddetallepago;
    }

    public Detallepago(Integer iddetallepago, Integer nofactura, Date fechacreacion, String usuariocreacion, boolean activo) {
        this.iddetallepago = iddetallepago;
        this.nofactura = nofactura;
        this.fechacreacion = fechacreacion;
        this.usuariocreacion = usuariocreacion;
        this.activo = activo;
    }

    public Integer getIddetallepago() {
        return iddetallepago;
    }

    public void setIddetallepago(Integer iddetallepago) {
        this.iddetallepago = iddetallepago;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public Integer getNofactura() {
        return nofactura;
    }

    public void setNofactura(Integer nofactura) {
        this.nofactura = nofactura;
    }

    public Date getFechapago() {
        return fechapago;
    }

    public void setFechapago(Date fechapago) {
        this.fechapago = fechapago;
    }

    public Integer getMontocobrado() {
        return montocobrado;
    }

    public void setMontocobrado(Integer montocobrado) {
        this.montocobrado = montocobrado;
    }

    public Integer getMontopagado() {
        return montopagado;
    }

    public void setMontopagado(Integer montopagado) {
        this.montopagado = montopagado;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public Date getFechacreacion() {
        return fechacreacion;
    }

    public void setFechacreacion(Date fechacreacion) {
        this.fechacreacion = fechacreacion;
    }

    public String getUsuariocreacion() {
        return usuariocreacion;
    }

    public void setUsuariocreacion(String usuariocreacion) {
        this.usuariocreacion = usuariocreacion;
    }

    public Date getFechamodificacion() {
        return fechamodificacion;
    }

    public void setFechamodificacion(Date fechamodificacion) {
        this.fechamodificacion = fechamodificacion;
    }

    public Date getFechaeliminacion() {
        return fechaeliminacion;
    }

    public void setFechaeliminacion(Date fechaeliminacion) {
        this.fechaeliminacion = fechaeliminacion;
    }

    public String getUsuarioeliminacion() {
        return usuarioeliminacion;
    }

    public void setUsuarioeliminacion(String usuarioeliminacion) {
        this.usuarioeliminacion = usuarioeliminacion;
    }

    public String getUsuariomodificacion() {
        return usuariomodificacion;
    }

    public void setUsuariomodificacion(String usuariomodificacion) {
        this.usuariomodificacion = usuariomodificacion;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Formapago getIdformapago() {
        return idformapago;
    }

    public void setIdformapago(Formapago idformapago) {
        this.idformapago = idformapago;
    }

    public Pago getIdpago() {
        return idpago;
    }

    public void setIdpago(Pago idpago) {
        this.idpago = idpago;
    }

    public Cobro getIdcobro() {
        return idcobro;
    }

    public void setIdcobro(Cobro idcobro) {
        this.idcobro = idcobro;
    }

    public Seriefactura getIdseriefactura() {
        return idseriefactura;
    }

    public void setIdseriefactura(Seriefactura idseriefactura) {
        this.idseriefactura = idseriefactura;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (iddetallepago != null ? iddetallepago.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Detallepago)) {
            return false;
        }
        Detallepago other = (Detallepago) object;
        if ((this.iddetallepago == null && other.iddetallepago != null) || (this.iddetallepago != null && !this.iddetallepago.equals(other.iddetallepago))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "tele.costa.api.entity.Detallepago[ iddetallepago=" + iddetallepago + " ]";
    }

}
