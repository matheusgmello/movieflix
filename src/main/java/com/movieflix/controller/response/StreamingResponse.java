package com.movieflix.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record StreamingResponse(
        @Schema(type = "integer", format = "int64", description = "ID do Serviço de Streaming", example = "1")
        Long id,
        @Schema(type = "string", description = "Nome da Plataforma", example = "Netflix")
        String name) {
}
