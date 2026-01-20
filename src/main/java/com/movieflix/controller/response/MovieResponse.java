package com.movieflix.controller.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record MovieResponse(@Schema(type = "Long", description = "ID do Filme")
                            Long id,
                            @Schema(type = "string", description = "Nome do Filme")
                            String title,
                            @Schema(type = "string", description = "Descrição do Filme")
                            String description,
                            @Schema(type = "string", format = "dd/MM/yyyy", description = "Data de lançamento do Filme")
                            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
                            LocalDate releaseDate,
                            @Schema(type = "number", format = "double", description = "Avaliação do Filme")
                            double rating,
                            @Schema(type = "array", format = "list", description = "Lista de Categorias do Filme")
                            List<CategoryResponse> categories,
                            @Schema(type = "array", format = "list", description = "Lista de Serviços de Streaming do Filme")
                            List<StreamingResponse> streamings) {
}
