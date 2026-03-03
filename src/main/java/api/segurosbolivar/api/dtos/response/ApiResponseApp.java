package api.segurosbolivar.api.dtos.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import java.time.LocalDateTime;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponseApp<T>(
        boolean exitoso,
        String mensaje,
        T data,
        Object errores,
        LocalDateTime timestamp
) {
    public static <T> ApiResponseApp<T> ok(T data) {
        return ApiResponseApp.<T>builder()
                .exitoso(true)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static <T> ApiResponseApp<T> ok(T data, String mensaje) {
        return ApiResponseApp.<T>builder()
                .exitoso(true)
                .mensaje(mensaje)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static <T> ApiResponseApp<T> error(String mensaje, Object errores) {
        return ApiResponseApp.<T>builder()
                .exitoso(false)
                .mensaje(mensaje)
                .errores(errores)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
