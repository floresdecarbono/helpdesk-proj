package com.floresdecarbono.helpdesk.models.enums;

public enum Cargo {
    ADMIN ("admin"),
    SOLICITANTE ("solicitante"),
    ATENDENTE ("atendente");

    private final String value;

    private Cargo(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
