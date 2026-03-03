package api.segurosbolivar.api.dtos.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import api.segurosbolivar.api.dtos.response.ClienteResponse.DatosClienteResponse;
import api.segurosbolivar.domain.enums.CoberturaSalud;
import api.segurosbolivar.domain.enums.EstadoPoliza;
import api.segurosbolivar.domain.enums.TipoPoliza;

public class PolizaResponse {
        /** Respuesta resumida de póliza
         * @param id El ID de la póliza.
         * @param numeroPoliza El número de la póliza.
         * @param tipoPoliza El tipo de póliza. Valores permitidos: VIDA, VEHICULO, SALUD.
         * @param estado El estado de la póliza. Valores permitidos: ACTIVA, INACTIVA, SUSPENDIDA, CANCELADA.
         * @param primaMensual La prima mensual de la póliza.
         * @param fechaInicio La fecha de inicio de la póliza.
         * @param fechaFin La fecha de fin de la póliza.
         */
        public record PolizaResumenResponse(
            Long id,
            String numeroPoliza,
            TipoPoliza tipoPoliza,
            EstadoPoliza estado,
            BigDecimal primaMensual,
            LocalDate fechaInicio,
            LocalDate fechaFin
        ) {}

        /** Respuesta de beneficiario
         * @param id El ID del beneficiario.
         * @param nombres Los nombres del beneficiario.
         * @param apellidos Los apellidos del beneficiario.
         * @param numeroDocumento El número de documento del beneficiario.
         * @param parentesco El parentesco del beneficiario con el titular de la póliza.
         * @param porcentajeBeneficio El porcentaje de beneficio asignado al beneficiario. Debe ser un número entero entre 0 y 100, y la suma de los porcentajes de beneficio de todos los beneficiarios de una póliza de vida debe ser igual a 100%.
         */
        public record BeneficiarioResponse(
            Long id,
            String nombres,
            String apellidos,
            String numeroDocumento,
            String parentesco,
            Integer porcentajeBeneficio
        ) {}

        /** Respuesta de vehículo
         * @param id El ID del vehículo.
         * @param placa La placa del vehículo.
         * @param marca La marca del vehículo.
         * @param modelo El modelo del vehículo.
         * @param anio El año del vehículo.
         * @param color El color del vehículo.
         */
        public record VehiculoResponse(
            Long id,
            String placa,
            String marca,
            String modelo,
            Integer anio,
            String color
        ) {}

        /** Respuesta de miembro familiar
         * @param id El ID del miembro familiar.
         * @param nombres Los nombres del miembro familiar.
         * @param apellidos Los apellidos del miembro familiar.
         * @param parentesco El parentesco del miembro familiar con el titular de la póliza de salud.
         * @param tarifaAdicional La tarifa adicional que se aplica a la prima mensual de la póliza de salud por incluir a este miembro familiar. Debe ser un número decimal positivo, y su valor depende de la cobertura de la póliza de salud (por ejemplo, para cobertura FAMILIAR la tarifa adicional puede ser del 20% de la prima mensual base por cada miembro familiar incluido).
         */
        public record MiembroFamiliaResponse(
            Long id,
            String nombres,
            String apellidos,
            String parentesco,
            BigDecimal tarifaAdicional
        ) {}

        /** Respuesta detallada de póliza de vida
         * @param id El ID de la póliza de vida.
         * @param numeroPoliza El número de la póliza de vida.
         * @param tipoPoliza El tipo de póliza. Siempre será VIDA para esta respuesta.
         * @param estado El estado de la póliza. Valores permitidos: ACTIVA, INACTIVA, SUSPENDIDA, CANCELADA.
         * @param primaMensual La prima mensual de la póliza de vida.
         * @param montoAsegurado El monto asegurado de la póliza de vida.
         * @param fechaInicio La fecha de inicio de la póliza de vida.
         * @param fechaFin La fecha de fin de la póliza de vida.
         * @param cliente La información del cliente titular de la póliza de vida, representada como un objeto DatosClienteResponse que contiene los datos personales del cliente (ID, tipo y número de documento, nombres, apellidos, email, teléfono y fecha de nacimiento).
         * @param beneficiarios La lista de beneficiarios asociados a la póliza de vida, representada como una lista de objetos BeneficiarioResponse que contienen los datos de cada beneficiario (ID, nombres, apellidos, número de documento, parentesco y porcentaje de beneficio).
         */
        public record PolizaVidaResponse(
            Long id,
            String numeroPoliza,
            TipoPoliza tipoPoliza,
            EstadoPoliza estado,
            BigDecimal primaMensual,
            BigDecimal montoAsegurado,
            LocalDate fechaInicio,
            LocalDate fechaFin,
            DatosClienteResponse cliente,
            List<BeneficiarioResponse> beneficiarios
        ) {}

        /** Respuesta detallada de póliza de vehículo 
         * @param id El ID de la póliza de vehículo.
         * @param numeroPoliza El número de la póliza de vehículo.
         * @param tipoPoliza El tipo de póliza. Siempre será VEHICULO para esta respuesta.
         * @param estado El estado de la póliza. Valores permitidos: ACTIVA, INACTIVA, SUSPENDIDA, CANCELADA.
         * @param primaMensual La prima mensual de la póliza de vehículo.
         * @param fechaInicio La fecha de inicio de la póliza de vehículo.
         * @param fechaFin La fecha de fin de la póliza de vehículo.
         * @param cliente La información del cliente titular de la póliza de vehículo, representada como un objeto DatosClienteResponse que contiene los datos personales del cliente (ID, tipo y número de documento, nombres, apellidos, email, teléfono y fecha de nacimiento).
         * @param vehiculos La lista de vehículos asegurados por la póliza de vehículo, representada como una lista de objetos VehiculoResponse que contienen los datos de cada vehículo (ID, placa, marca, modelo, año y color).
        */
        public record PolizaVehiculoResponse(
            Long id,
            String numeroPoliza,
            TipoPoliza tipoPoliza,
            EstadoPoliza estado,
            BigDecimal primaMensual,
            LocalDate fechaInicio,
            LocalDate fechaFin,
            DatosClienteResponse cliente,
            List<VehiculoResponse> vehiculos
        ) {}

        /** Respuesta detallada de póliza de salud 
         * @param id El ID de la póliza de salud.
         * @param numeroPoliza El número de la póliza de salud.
         * @param tipoPoliza El tipo de póliza. Siempre será SALUD para esta respuesta.
         * @param estado El estado de la póliza. Valores permitidos: ACTIVA, INACTIVA, SUSPENDIDA, CANCELADA.
         * @param primaMensual La prima mensual de la póliza de salud.
         * @param fechaInicio La fecha de inicio de la póliza de salud.
         * @param fechaFin La fecha de fin de la póliza de salud.
         * @param cliente La información del cliente titular de la póliza de salud, representada como un objeto DatosClienteResponse que contiene los datos personales del cliente (ID, tipo y número de documento, nombres, apellidos, email, teléfono y fecha de nacimiento).
         * @param cobertura La cobertura de la póliza de salud. Valores permitidos: BASICA, COMPLETA, FAMILIAR.
         * @param miembrosFamilia La lista de miembros familiares incluidos en la póliza de salud, representada como una lista de objetos MiembroFamiliaResponse que contienen los datos de cada miembro familiar (ID, nombres, apellidos, parentesco y tarifa adicional).
         * La cobertura de la póliza de salud determina qué miembros familiares pueden incluirse y qué tarifa adicional se aplica a la prima mensual de la póliza de salud por cada miembro familiar incluido. Por ejemplo, para cobertura BASICA solo se permite incluir al cónyuge del titular con una tarifa adicional del 10% de la prima mensual base, para cobertura COMPLETA se permiten incluir al cónyuge y a los hijos del titular con una tarifa adicional del 20% de la prima mensual base por cada miembro familiar incluido, y para cobertura FAMILIAR se permiten incluir al cónyuge, a los hijos y a los padres del titular con una tarifa adicional del 30% de la prima mensual base por cada miembro familiar incluido.
        */
        public record PolizaSaludResponse(
            Long id,
            String numeroPoliza,
            TipoPoliza tipoPoliza,
            EstadoPoliza estado,
            BigDecimal primaMensual,
            CoberturaSalud cobertura,
            LocalDate fechaInicio,
            LocalDate fechaFin,
            DatosClienteResponse cliente,
            List<MiembroFamiliaResponse> miembrosFamilia
        ) {}
}
