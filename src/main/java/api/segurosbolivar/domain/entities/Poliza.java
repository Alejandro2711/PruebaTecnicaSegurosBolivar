package api.segurosbolivar.domain.entities;

import api.segurosbolivar.domain.enums.EstadoPoliza;
import api.segurosbolivar.domain.enums.TipoPoliza;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad base para todos los tipos de póliza.
 * Usa herencia tipo JOINED — cada subtipo tiene su propia tabla.
 *
 * <p>Subclases:
 * <ul>
 *   <li>{@link PolizaVida} - Póliza de vida</li>
 *   <li>{@link PolizaVehiculo} - Póliza de vehículo</li>
 *   <li>{@link PolizaSalud} - Póliza de salud</li>
 * </ul>
 */
@Entity
@Table(name = "polizas")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "tipoPoliza", discriminatorType = DiscriminatorType.STRING)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public abstract class Poliza {

    /**
     * ID autogenerado de la póliza. No se expone en la API, se utiliza internamente para la gestión de la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Número único de la póliza. Es un campo obligatorio que identifica de manera única cada póliza en el sistema. Se valida que no sea nulo, que su longitud no exceda los 50 caracteres y que sea único en la base de datos para garantizar la unicidad de cada póliza.
     */
    @Column(name = "numero_poliza", nullable = false, unique = true, length = 50)
    private String numeroPoliza;

    /**
     * Tipo de póliza. Es un campo que indica el tipo de póliza (VIDA, VEHICULO, SALUD). Se utiliza como columna discriminadora en la estrategia de herencia JOINED para diferenciar entre los distintos tipos de pólizas. Este campo se asigna automáticamente según la subclase de Poliza que se esté utilizando y no se puede modificar directamente.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "tipoPoliza", insertable = false, updatable = false)
    private TipoPoliza tipoPoliza;

    /**
     * Cliente asociado a la póliza. Es una relación obligatoria, ya que una póliza debe estar vinculada a un cliente registrado en el sistema. Se utiliza para gestionar las pólizas dentro del contexto de los clientes y facilitar la consulta de las pólizas asociadas a cada cliente.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "clienteId", nullable = false)
    private Cliente cliente;

    /**
     * Estado de la póliza. Es un campo que indica el estado actual de la póliza (ACTIVA, SUSPENDIDA, CANCELADA). Se utiliza para gestionar el ciclo de vida de la póliza y controlar su validez en el sistema. Este campo se actualiza automáticamente según las acciones realizadas sobre la póliza (por ejemplo, suspensión por falta de pago, cancelación por solicitud del cliente, etc.) y no se puede modificar directamente.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    @Builder.Default
    private EstadoPoliza estado = EstadoPoliza.ACTIVA;

    /** 
     * Prima mensual de la póliza 
     */
    @Column(name = "primaMensual", nullable = false, precision = 15, scale = 2)
    private BigDecimal primaMensual;

    /**
     * Fecha de inicio de la póliza. Es un campo obligatorio que indica la fecha en que la póliza entra en vigor. Se valida que no sea nulo para garantizar la integridad de los datos y permitir cálculos relacionados con la vigencia de la póliza.
     */
    @Column(name = "fechaInicio", nullable = false)
    private LocalDate fechaInicio;

    /**
     * Fecha de fin de la póliza. Es un campo opcional que indica la fecha en que la póliza termina su vigencia. Si se proporciona, se valida que sea posterior a la fecha de inicio para garantizar la integridad de los datos y permitir cálculos relacionados con la vigencia de la póliza. Si no se proporciona, se asume que la póliza es indefinida hasta que se cancele o suspenda.
     */
    @Column(name = "fechaFin")
    private LocalDate fechaFin;
    
    /**
     * Fecha de creación del registro. Se asigna automáticamente al crear la póliza y no se puede modificar posteriormente. Es útil para auditoría y seguimiento de cambios en la base de datos.
     */
    @CreationTimestamp
    @Column(name = "fechaCreacion", updatable = false)
    private LocalDateTime fechaCreacion;

    /**
     * Fecha de última actualización del registro. Se actualiza automáticamente cada vez que se modifica la póliza. Es útil para auditoría y seguimiento de cambios en la base de datos.
     */
    @UpdateTimestamp
    @Column(name = "fechaActualizacion")
    private LocalDateTime fechaActualizacion;
}
