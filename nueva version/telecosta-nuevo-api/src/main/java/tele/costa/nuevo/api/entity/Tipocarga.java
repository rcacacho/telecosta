package tele.costa.nuevo.api.entity;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 *
 * @author rcacacho
 */
@Entity
@Table(name = "tipocarga")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Tipocarga.findAll", query = "SELECT t FROM Tipocarga t"),
    @NamedQuery(name = "Tipocarga.findByIdtipocarga", query = "SELECT t FROM Tipocarga t WHERE t.idtipocarga = :idtipocarga"),
    @NamedQuery(name = "Tipocarga.findByNombre", query = "SELECT t FROM Tipocarga t WHERE t.nombre = :nombre"),
    @NamedQuery(name = "Tipocarga.findByDescripcion", query = "SELECT t FROM Tipocarga t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "Tipocarga.findByFechacreacion", query = "SELECT t FROM Tipocarga t WHERE t.fechacreacion = :fechacreacion"),
    @NamedQuery(name = "Tipocarga.findByUsuariocreacion", query = "SELECT t FROM Tipocarga t WHERE t.usuariocreacion = :usuariocreacion"),
    @NamedQuery(name = "Tipocarga.findByFechamodificacion", query = "SELECT t FROM Tipocarga t WHERE t.fechamodificacion = :fechamodificacion"),
    @NamedQuery(name = "Tipocarga.findByUsuariomodificacion", query = "SELECT t FROM Tipocarga t WHERE t.usuariomodificacion = :usuariomodificacion"),
    @NamedQuery(name = "Tipocarga.findByActivo", query = "SELECT t FROM Tipocarga t WHERE t.activo = :activo")})
public class Tipocarga implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "idtipocarga")
    private Integer idtipocarga;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "nombre")
    private String nombre;

    @Size(max = 250)
    @Column(name = "descripcion")
    private String descripcion;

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

    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;

    @OneToMany(mappedBy = "idtipocarga", fetch = FetchType.LAZY)
    private List<Bitacorainventario> bitacorainventarioList;

    public Tipocarga() {
    }

    public Tipocarga(Integer idtipocarga) {
        this.idtipocarga = idtipocarga;
    }

    public Tipocarga(Integer idtipocarga, String nombre, Date fechacreacion, String usuariocreacion, boolean activo) {
        this.idtipocarga = idtipocarga;
        this.nombre = nombre;
        this.fechacreacion = fechacreacion;
        this.usuariocreacion = usuariocreacion;
        this.activo = activo;
    }

    public Integer getIdtipocarga() {
        return idtipocarga;
    }

    public void setIdtipocarga(Integer idtipocarga) {
        this.idtipocarga = idtipocarga;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idtipocarga != null ? idtipocarga.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Tipocarga)) {
            return false;
        }
        Tipocarga other = (Tipocarga) object;
        if ((this.idtipocarga == null && other.idtipocarga != null) || (this.idtipocarga != null && !this.idtipocarga.equals(other.idtipocarga))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "tele.costa.api.entity.Tipocarga[ idtipocarga=" + idtipocarga + " ]";
    }

    @XmlTransient
    public List<Bitacorainventario> getBitacorainventarioList() {
        return bitacorainventarioList;
    }

    public void setBitacorainventarioList(List<Bitacorainventario> bitacorainventarioList) {
        this.bitacorainventarioList = bitacorainventarioList;
    }

}
