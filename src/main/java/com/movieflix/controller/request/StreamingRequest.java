package com.movieflix.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

@Builder
public record StreamingRequest(
        @Schema(type = "string", description = "Nome do Serviço de Streaming", example = "Disney+")
        @NotEmpty(message = "Nome do serviço Streaming é obrigatório")
        String name) {
}
