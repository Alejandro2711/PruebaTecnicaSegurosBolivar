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

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_poliza", nullable = false, unique = true, length = 50)
    private String numeroPoliza;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipoPoliza", insertable = false, updatable = false)
    private TipoPoliza tipoPoliza;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "clienteId", nullable = false)
    private Cliente cliente;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    @Builder.Default
    private EstadoPoliza estado = EstadoPoliza.ACTIVA;

    /** Prima mensual de la póliza */
    @Column(name = "primaMensual", nullable = false, precision = 15, scale = 2)
    private BigDecimal primaMensual;

    @Column(name = "fechaInicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fechaFin")
    private LocalDate fechaFin;
    
    @CreationTimestamp
    @Column(name = "fechaCreacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @UpdateTimestamp
    @Column(name = "fechaActualizacion")
    private LocalDateTime fechaActualizacion;
}
