package api.segurosbolivar.api.exception;

import api.segurosbolivar.api.dtos.response.ApiResponseApp;
import api.segurosbolivar.domain.exceptions.ReglaNegocioException;
import api.segurosbolivar.domain.exceptions.RecursoNoEncontradoException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * Manejador global de excepciones para toda la API.
 * Intercepta excepciones y devuelve respuestas HTTP apropiadas.
 *
 * <p>Mapeo de excepciones a códigos HTTP:
 * <ul>
 *   <li>{@link RecursoNoEncontradoException} → 404 Not Found</li>
 *   <li>{@link ReglaNegocioException} → 422 Unprocessable Entity</li>
 *   <li>{@link MethodArgumentNotValidException} → 400 Bad Request</li>
 *   <li>{@link Exception} → 500 Internal Server Error</li>
 * </ul>
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * Maneja recursos no encontrados — HTTP 404.
     */
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<ApiResponseApp<Void>> handleNotFound(RecursoNoEncontradoException ex) {
        log.warn("Recurso no encontrado: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponseApp.error(ex.getMessage(), null));
    }

    /**
     * Maneja violaciones de reglas de negocio — HTTP 422.
     */
    @ExceptionHandler(ReglaNegocioException.class)
    public ResponseEntity<ApiResponseApp<Void>> handleReglaNegocio(ReglaNegocioException ex) {
        log.warn("Regla de negocio violada: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.valueOf(422))
                .body(ApiResponseApp.error(ex.getMessage(), null));
    }

    /**
     * Maneja errores de validación de campos — HTTP 400.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseApp<Void>> handleValidacion(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String campo = ((FieldError) error).getField();
            errores.put(campo, error.getDefaultMessage());
        });
        log.warn("Errores de validación: {}", errores);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponseApp.error("Error de validación en los datos enviados", errores));
    }

    /**
     * Maneja cualquier excepción no controlada — HTTP 500.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseApp<Void>> handleGeneral(Exception ex) {
        log.error("Error no ApiResponseApp: ", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponseApp.error("Error interno del servidor. Por favor intente más tarde.", null));
    }
}
