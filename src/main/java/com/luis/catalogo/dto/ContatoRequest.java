package com.luis.catalogo.dto;

public record ContatoRequest(
        String nome,
        String email,
        String telefone
) {
}
