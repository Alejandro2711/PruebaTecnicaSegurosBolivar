package api.segurosbolivar.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

/**
 * Miembro familiar cubierto en una póliza de salud.
 * Puede ser padre, madre, cónyuge o hijo del titular.
 */
@Entity
@Table(name = "miembrosFamilia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MiembroFamilia {

    /**
     * ID autogenerado del miembro familiar. No se expone en la API, se utiliza internamente para la gestión de la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Información de la persona miembro familiar. Se asocia a una entidad Persona que contiene sus datos personales (nombre, documento, etc.). Esta relación es obligatoria, ya que un miembro familiar debe ser una persona registrada en el sistema.
     */
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "personaId", nullable = false )
    private Persona persona;

    /**
     * Parentesco: PADRE, MADRE, CONYUGE, HIJO
     */
    @Column(name = "parentesco", nullable = false, length = 20)
    private String parentesco;

    /** 
     * Tarifa adicional que genera este miembro en la póliza 
     */
    @Column(name = "tarifaAdicional")
    private java.math.BigDecimal tarifaAdicional;

    /**
     * Póliza de salud a la que está asociado este miembro familiar. Es una relación obligatoria, ya que un miembro familiar no puede existir sin estar vinculado a una póliza de salud. Se utiliza para gestionar los miembros familiares dentro del contexto de la póliza y calcular la prima total de la póliza considerando las tarifas adicionales de cada miembro.
     */
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "polizaSaludId", nullable = false)
    private PolizaSalud polizaSalud;

    /**
     * Fecha de creación del registro. Se asigna automáticamente al crear el miembro familiar y no se puede modificar posteriormente. Es útil para auditoría y seguimiento de cambios en la base de datos.
     */
    @CreationTimestamp
    @Column(name = "fechaCreacion", updatable = false)
    private LocalDateTime fechaCreacion;

    /**
     * Fecha de última actualización del registro. Se actualiza automáticamente cada vez que se modifica el miembro familiar. Es útil para auditoría y seguimiento de cambios en la base de datos.
     */
    @UpdateTimestamp
    @Column(name = "fechaActualizacion")
    private LocalDateTime fechaActualizacion;
}
