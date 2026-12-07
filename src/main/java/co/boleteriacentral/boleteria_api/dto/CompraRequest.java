package co.boleteriacentral.boleteria_api.dto;

import jakarta.validation.constraints.NotNull;

public record CompraRequest(
        @NotNull(message = "El evento es obligatorio")
        Long eventoId) {
}
