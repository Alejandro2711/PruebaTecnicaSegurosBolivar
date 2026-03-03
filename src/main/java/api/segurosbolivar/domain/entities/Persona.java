package api.segurosbolivar.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import api.segurosbolivar.domain.enums.TipoDocumento;

/**
 * Entidad que representa a una persona en el sistema. Esta entidad se utiliza para almacenar la información personal de los clientes y beneficiarios de las pólizas. Contiene campos como tipo y número de documento, nombres, apellidos, email, teléfono y fecha de nacimiento. Se asegura que el número de documento sea único por tipo de documento, y que el email también sea único en la base de datos.
 */
@Entity
@Table(name = "personas", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"tipoDocumento", "numeroDocumento"}),
    @UniqueConstraint(columnNames = {"email"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Persona {

    /**
     * ID autogenerado de la persona. No se expone en la API, se utiliza internamente para la gestión de la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * Tipo de documento de identidad. Es un campo obligatorio que indica el tipo de documento (por ejemplo, CÉDULA, NIT, PASAPORTE). Se valida que no sea nulo y que su longitud no exceda los 20 caracteres. Este campo, junto con el número de documento, debe ser único en la base de datos para evitar duplicados.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "tipoDocumento", nullable = false, length = 20)
    private TipoDocumento tipoDocumento;

    /**
     * Número de documento de identidad. Es un campo obligatorio que contiene el número del documento correspondiente al tipo de documento. Se valida que no sea nulo, que su longitud no exceda los 15 caracteres y que sea único en combinación con el tipo de documento para garantizar la unicidad de cada persona en la base de datos.
     */
    @Column(name = "numeroDocumento", nullable = false, unique = true, length = 15)
    private String numeroDocumento;

    /**
     * Nombres de la persona. Es un campo obligatorio que contiene los nombres de la persona. Se valida que no sea nulo y que su longitud no exceda los 100 caracteres para garantizar la integridad de los datos.
     */
    @Column(name = "nombres", nullable = false, length = 100)
    private String nombres;

    /**
     * Apellidos de la persona. Es un campo obligatorio que contiene los apellidos de la persona. Se valida que no sea nulo y que su longitud no exceda los 100 caracteres para garantizar la integridad de los datos.
     */
    @Column(name = "apellidos", nullable = false, length = 100)
    private String apellidos;

    /**
     * Correo electrónico de la persona. Es un campo obligatorio que contiene el email de la persona. Se valida que no sea nulo, que su longitud no exceda los 100 caracteres y que sea único en la base de datos para garantizar la unicidad de cada persona en términos de contacto.
     */
    @Column(name = "email", nullable = false, length = 100)
    private String email;

    /**
     * Número de teléfono de la persona. Es un campo obligatorio que contiene el teléfono de la persona. Se valida que no sea nulo y que su longitud no exceda los 100 caracteres para garantizar la integridad de los datos.
     */
    @Column(name = "telefono", nullable = false, length = 100)
    private String telefono;

    /**
     * Fecha de nacimiento de la persona. Es un campo obligatorio que contiene la fecha de nacimiento de la persona. Se valida que no sea nulo para garantizar la integridad de los datos y permitir cálculos relacionados con la edad en el contexto de las pólizas de seguros.
     */
    @Column(name = "fechaNacimiento", nullable = false)
    private LocalDateTime fechaNacimiento;

    /**
     * Fecha de creación del registro. Se asigna automáticamente al crear la persona y no se puede modificar posteriormente. Es útil para auditoría y seguimiento de cambios en la base de datos.
     */
    @CreationTimestamp
    @Column(name = "fechaCreacion", updatable = false)
    private LocalDateTime fechaCreacion;

    /**
     * Fecha de última actualización del registro. Se actualiza automáticamente cada vez que se modifica la persona. Es útil para auditoría y seguimiento de cambios en la base de datos.
     */
    @UpdateTimestamp
    @Column(name = "fechaActualizacion")
    private LocalDateTime fechaActualizacion;
}
