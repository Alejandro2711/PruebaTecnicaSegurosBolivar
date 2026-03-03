package api.segurosbolivar.domain.entities;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;
import lombok.*;


/**
 * Entidad que representa a un cliente en el sistema de seguros. Un cliente es una persona que tiene una relación contractual con la compañía de seguros y puede tener una o varias pólizas asociadas. La entidad Cliente se relaciona con la entidad Persona, que contiene los datos personales del cliente (nombre, documento, etc.). Además, un cliente puede estar activo o inactivo, lo que permite gestionar su estado dentro del sistema sin eliminar su información histórica.
 */
@Entity
@Table(name = "clientes", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"personaId"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {

    /**
     * ID autogenerado del cliente. No se expone en la API, se utiliza internamente para la gestión de la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * Información de la persona cliente. Se asocia a una entidad Persona que contiene sus datos personales (nombre, documento, etc.). Esta relación es obligatoria, ya que un cliente debe ser una persona registrada en el sistema. Se utiliza para gestionar los clientes dentro del contexto de las pólizas y otros servicios relacionados.
     */
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "personaId", nullable = false )
    private Persona persona;

    /**
     * Indica si el cliente está activo o inactivo. Un cliente activo es aquel que tiene una relación contractual vigente con la compañía de seguros y puede tener pólizas activas. Un cliente inactivo es aquel que ha terminado su relación contractual o ha sido desactivado por alguna razón (por ejemplo, falta de pago, solicitud del cliente, etc.). Este campo permite gestionar el estado del cliente sin eliminar su información histórica, lo que es importante para auditoría y análisis de datos.
     */
    @Column(name = "activo", nullable = false)
    @Builder.Default
    private Boolean activo = true;

    /**
     * Fecha de creación del registro. Se asigna automáticamente al crear el cliente y no se puede modificar posteriormente. Es útil para auditoría y seguimiento de cambios en la base de datos.
     */
    @CreationTimestamp
    @Column(name = "fechaCreacion", updatable = false)
    private LocalDateTime fechaCreacion;

    /**
     * Fecha de última actualización del registro. Se actualiza automáticamente cada vez que se modifica el cliente. Es útil para auditoría y seguimiento de cambios en la base de datos.
     */
    @UpdateTimestamp
    @Column(name = "fechaActualizacion")
    private LocalDateTime fechaActualizacion;
}
