package api.segurosbolivar.services.interfaces;

import api.segurosbolivar.domain.entities.Persona;
import api.segurosbolivar.domain.enums.TipoDocumento;

public interface IPersonaService {


    /**
     * Busca una persona por su número de documento y tipo de documento. Este método recibe el número de documento y el tipo de documento como parámetros y consulta la base de datos para encontrar la persona correspondiente. Si se encuentra una persona que coincida con el número de documento y el tipo de documento proporcionados, devuelve el objeto Persona con todos sus datos. Si no se encuentra ninguna persona que coincida, devuelve null o lanza una excepción según la implementación.
     * @param numeroDocumento El número de documento de la persona a buscar.
     * @param tipoDocumento El tipo de documento de la persona a buscar.
     * @return El objeto Persona si se encuentra una persona que coincida con el número de documento y el tipo de documento proporcionados, o null/lanza una excepción si no se encuentra ninguna persona que coincida.
     */
    Persona buscarPersonaPorNumeroDocumentoTipoDocumento(String numeroDocumento, TipoDocumento tipoDocumento);

    /**
     * Verifica si existe una persona con el mismo email. Esta verificación es importante para garantizar la unicidad de cada persona en la base de datos y evitar duplicados que puedan causar problemas en la gestión de clientes, pólizas y otros servicios relacionados. El método recibe un email como parámetro y consulta la base de datos para verificar si ya existe una persona registrada con ese email. Si se encuentra una persona con el mismo email, devuelve true; de lo contrario, devuelve false. Esta operación se utiliza principalmente durante la creación o actualización de clientes para asegurarse de que no se asignen emails duplicados a diferentes personas.
     * @param email
     * @return
     */
    boolean existePersonaPorEmail(String email);

}
