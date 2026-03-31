package com.luis.catalogo.dto;

import java.time.LocalDateTime;

public record ContatoResponse(
        Long id,
        String nome,
        String email,
        String telefone,
        LocalDateTime dataCadastro
) {
}
