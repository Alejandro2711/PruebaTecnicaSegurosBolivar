package api.segurosbolivar.domain.entities;

import api.segurosbolivar.domain.enums.CoberturaSalud;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

/**
 * Póliza de salud.
 *
 * <p>Reglas de negocio — tipos de cobertura:
 * <ul>
 *   <li>{@link CoberturaSalud#SOLO_CLIENTE} - Solo aplica para el titular.</li>
 *   <li>{@link CoberturaSalud#CLIENTE_PADRES} - Cliente más sus padres. Tarifa adicional por cada padre.</li>
 *   <li>{@link CoberturaSalud#CLIENTE_FAMILIA} - Cliente, cónyuge e hijos. Tarifa adicional por cada uno.</li>
 * </ul>
 */
@Entity
@Table(name = "polizasSalud")
@DiscriminatorValue("SALUD")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class PolizaSalud extends Poliza {

    /** 
     * Tipo de cobertura de la póliza de salud 
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "cobertura", nullable = false, length = 30)
    private CoberturaSalud cobertura;

    /** 
     * Miembros familiares cubiertos (padres, cónyuge, hijos) 
     */
    @OneToMany(mappedBy = "polizaSalud", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<MiembroFamilia> miembrosFamilia;
}
