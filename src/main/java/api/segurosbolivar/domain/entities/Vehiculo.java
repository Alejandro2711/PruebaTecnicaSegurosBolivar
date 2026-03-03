package api.segurosbolivar.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * Vehículo asegurado en una póliza de vehículo.
 * Un cliente puede tener N vehículos en una o múltiples pólizas.
 */
@Entity
@Table(name = "vehiculos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehiculo {

    /**
     * ID autogenerado del vehículo. No se expone en la API, se utiliza internamente para la gestión de la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Placa del vehículo. Es un campo obligatorio que identifica de manera única al vehículo dentro del sistema. Se valida que no sea nulo, que su longitud no exceda los 10 caracteres y que sea único en la base de datos para garantizar la integridad de los datos y evitar duplicados.
     */
    @Column(name = "placa", nullable = false, unique = true, length = 10)
    private String placa;

    /**
     * Marca del vehículo. Es un campo obligatorio que indica la marca del vehículo (por ejemplo, Toyota, Ford, BMW). Se valida que no sea nulo y que su longitud no exceda los 50 caracteres para garantizar la integridad de los datos.
     */
    @Column(name = "marca", nullable = false, length = 50)
    private String marca;

    /**
     * Modelo del vehículo. Es un campo obligatorio que indica el modelo del vehículo (por ejemplo, Corolla, Mustang, X5). Se valida que no sea nulo y que su longitud no exceda los 50 caracteres para garantizar la integridad de los datos.
     */
    @Column(name = "modelo", nullable = false, length = 50)
    private String modelo;

    /**
     * Año de fabricación del vehículo. Es un campo obligatorio que indica el año en que fue fabricado el vehículo. Se valida que no sea nulo y que su valor sea razonable (por ejemplo, entre 1900 y el año actual) para garantizar la integridad de los datos.
     */
    @Column(name = "anio", nullable = false)
    private Integer anio;

    /**
     * Color del vehículo. Es un campo opcional que indica el color del vehículo. Se valida que su longitud no exceda los 30 caracteres para garantizar la integridad de los datos.
     */
    @Column(name = "color", length = 30)
    private String color;

    /**
     * Número de identificación del vehículo (VIN). Es un campo opcional que contiene el número de identificación del vehículo. Se valida que su longitud no exceda los 20 caracteres para garantizar la integridad de los datos.
     */
    @Column(name = "vin", length = 20)
    private String vin;

    /**
     * Póliza de vehículo a la que está asociado este vehículo. Es una relación obligatoria, ya que un vehículo no puede existir sin estar vinculado a una póliza de vehículo. Se utiliza para gestionar los vehículos dentro del contexto de la póliza y facilitar la consulta de los vehículos asociados a cada póliza.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "polizaVehiculoId", nullable = false)
    private PolizaVehiculo polizaVehiculo;

    /**
     * Fecha de creación del registro. Se asigna automáticamente al crear el vehículo y no se puede modificar posteriormente. Es útil para auditoría y seguimiento de cambios en la base de datos.
     */
    @CreationTimestamp
    @Column(name = "fechaCreacion", updatable = false)
    private LocalDateTime fechaCreacion;

    /**
     * Fecha de última actualización del registro. Se actualiza automáticamente cada vez que se modifica el vehículo. Es útil para auditoría y seguimiento de cambios en la base de datos.
     */
    @UpdateTimestamp
    @Column(name = "fechaActualizacion")
    private LocalDateTime fechaActualizacion;
}
