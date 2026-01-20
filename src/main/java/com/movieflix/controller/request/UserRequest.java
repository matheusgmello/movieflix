package com.movieflix.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;

public record UserRequest(
        @Schema(type = "string", description = "Nome completo do usuário", example = "Admin Movieflix")
        String name,
        @Schema(type = "string", description = "E-mail para cadastro e login", example = "admin@movieflix.com")
        String email,
        @Schema(type = "string", description = "Senha de acesso (mínimo 6 caracteres)", example = "123456")
        String password) {
}
