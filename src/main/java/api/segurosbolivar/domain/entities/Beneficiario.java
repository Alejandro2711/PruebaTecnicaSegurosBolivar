package api.segurosbolivar.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * Beneficiario de una póliza de vida.
 * Puede ser un familiar o cualquier persona designada por el titular para recibir el beneficio en caso de fallecimiento.
 */
@Entity
@Table(name = "beneficiarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beneficiario {
    /**
     * ID autogenerado del beneficiario. No se expone en la API, se utiliza internamente para la gestión de la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Información de la persona beneficiaria. Se asocia a una entidad Persona que contiene sus datos personales (nombre, documento, etc.). Esta relación es obligatoria, ya que un beneficiario debe ser una persona registrada en el sistema.
     */
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "personaId", nullable = false )
    private Persona persona;

    /**
     * Parentesco del beneficiario con el titular de la póliza. Puede ser padre, madre, cónyuge, hijo u otro. Este campo es opcional, pero se recomienda para facilitar la identificación del beneficiario y su relación con el titular. Se valida que no exceda los 50 caracteres.
     */
    @Column(name = "parentesco", length = 50)
    private String parentesco;

    /** 
     * Porcentaje de beneficio asignado (debe sumar 100% entre todos los beneficiarios) 
     * */
    @Column(name = "porcentajeBeneficio")
    private Integer porcentajeBeneficio;

    /**
     * Póliza de vida a la que está asociado este beneficiario. Es una relación obligatoria, ya que un beneficiario no puede existir sin estar vinculado a una póliza de vida. Se utiliza para gestionar los beneficiarios dentro del contexto de la póliza y calcular el beneficio correspondiente en caso de fallecimiento del titular.
     */
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "polizaVidaId", nullable = false)
    private PolizaVida polizaVida;

    /**
     * Fecha de creación del registro. Se asigna automáticamente al crear el beneficiario y no se puede modificar posteriormente. Es útil para auditoría y seguimiento de cambios en la base de datos.
     */
    @CreationTimestamp
    @Column(name = "fechaCreacion", updatable = false)
    private LocalDateTime fechaCreacion;

    /**
     * Fecha de última actualización del registro. Se actualiza automáticamente cada vez que se modifica el beneficiario. Es útil para auditoría y seguimiento de cambios en la base de datos.
     */
    @UpdateTimestamp
    @Column(name = "fechaActualizacion")
    private LocalDateTime fechaActualizacion;
}
