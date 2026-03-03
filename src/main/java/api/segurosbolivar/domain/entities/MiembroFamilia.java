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

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "personaId", nullable = false )
    private Persona persona;

    /**
     * Parentesco: PADRE, MADRE, CONYUGE, HIJO
     */
    @Column(name = "parentesco", nullable = false, length = 20)
    private String parentesco;

    /** Tarifa adicional que genera este miembro en la póliza */
    @Column(name = "tarifaAdicional")
    private java.math.BigDecimal tarifaAdicional;

    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "polizaSaludId", nullable = false)
    private PolizaSalud polizaSalud;

    @CreationTimestamp
    @Column(name = "fechaCreacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @UpdateTimestamp
    @Column(name = "fechaActualizacion")
    private LocalDateTime fechaActualizacion;
}
