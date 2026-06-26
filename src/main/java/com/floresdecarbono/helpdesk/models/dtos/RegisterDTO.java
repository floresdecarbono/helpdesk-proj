package com.floresdecarbono.helpdesk.models.dtos;

import com.floresdecarbono.helpdesk.models.enums.Cargo;

public record RegisterDTO(String email, String password, String role) {
}
