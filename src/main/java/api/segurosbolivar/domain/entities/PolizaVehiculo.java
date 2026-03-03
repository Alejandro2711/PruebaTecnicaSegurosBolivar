package api.segurosbolivar.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

/**
 * Póliza de vehículo.
 *
 * <p>Reglas de negocio:
 * <ul>
 *   <li>Un cliente puede tener N vehículos en una o múltiples pólizas.</li>
 *   <li>Un vehículo se identifica por su placa única.</li>
 * </ul>
 */
@Entity
@Table(name = "polizasVehiculo")
@DiscriminatorValue("VEHICULO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class PolizaVehiculo extends Poliza {

    /** 
     * Vehículos cubiertos por esta póliza 
     */
    @OneToMany(mappedBy = "polizaVehiculo", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Vehiculo> vehiculos;
}
