package com.movieflix.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record CategoryResponse(
        @Schema(type = "Long", format = "int64", description = "ID da Categoria", example = "1")
        Long id,

        @Schema(type = "string", description = "Nome da Categoria", example = "Ação")
        String name
) {
}