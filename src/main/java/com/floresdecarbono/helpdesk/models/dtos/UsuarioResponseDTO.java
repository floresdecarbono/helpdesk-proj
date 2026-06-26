package com.floresdecarbono.helpdesk.models.dtos;


public record UsuarioResponseDTO(
        Long id,
        String email,
        String roleTitle,
        Boolean active
) {}
