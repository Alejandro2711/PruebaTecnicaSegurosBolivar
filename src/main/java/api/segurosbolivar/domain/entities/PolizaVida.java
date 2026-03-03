package api.segurosbolivar.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.List;

/**
 * Póliza de vida.
 *
 * <p>Reglas de negocio:
 * <ul>
 *   <li>Solo puede existir 1 póliza de vida activa por cliente.</li>
 *   <li>Puede tener máximo 2 beneficiarios.</li>
 *   <li>Los porcentajes de beneficio deben sumar 100%.</li>
 * </ul>
 */
@Entity
@Table(name = "polizasVida")
@DiscriminatorValue("VIDA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class PolizaVida extends Poliza {

    /** 
     * Monto asegurado en caso de fallecimiento 
     */
    @Column(name = "monto_asegurado", nullable = false, precision = 15, scale = 2)
    private BigDecimal montoAsegurado;

    /**
     * Beneficiarios de la póliza.
     * Máximo 2 beneficiarios permitidos.
     */
    @OneToMany(mappedBy = "polizaVida", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Beneficiario> beneficiarios;
}
