package com.floresdecarbono.helpdesk.models.dtos;

public record TicketRequestDTO(String titulo, String descricao, String prioridade, Long categoriaId) {
}
