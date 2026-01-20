package com.movieflix.controller.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;

import java.time.LocalDate;
import java.util.List;

public record MovieRequest(@Schema(type = "string", description = "Nome do Filme")
                           @NotEmpty(message = "Título do Filme é obrigatório") String title,
                           @Schema(type = "string", description = "Descrição do Filme")
                           String description,
                           @Schema(type = "string", format = "dd/MM/yyyy", description = "Data de lançamento do Filme")
                           @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
                           LocalDate releaseDate,
                           @Schema(type = "number", format = "double", description = "Avaliação do Filme")
                           double rating,
                           @Schema(type = "array", format = "list", description = "Lista de IDs das Categorias do Filme")
                           List<Long> categories,
                           @Schema(type = "array", format = "list", description = "Lista de IDs dos Serviços de Streaming do Filme")
                           List<Long> streamings) {


}
