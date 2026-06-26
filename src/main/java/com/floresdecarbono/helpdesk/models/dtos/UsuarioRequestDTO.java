package com.floresdecarbono.helpdesk.models.dtos;

public record UsuarioRequestDTO(
        String email,
        String password,
        String roleTitle
){}
