package com.movieflix.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;

public record LoginResponse (
        @Schema(type = "string", description = "Token JWT gerado para autenticação",
                example = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImV4cCI6MTYy...")
        String token) {
}
