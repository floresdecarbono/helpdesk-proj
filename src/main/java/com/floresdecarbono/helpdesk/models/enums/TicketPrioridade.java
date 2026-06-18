package com.floresdecarbono.helpdesk.models.enums;

public enum TicketPrioridade {
    BAIXA("baixa"),
    MEDIA("media"),
    ALTA("alta"),
    CRITICA("critica");

    private String value;

    TicketPrioridade(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static TicketPrioridade setValue(String value) {
        switch (value.toLowerCase()) {
            case "baixa" -> {
                return BAIXA;
            }
            case "media" -> {
                return MEDIA;
            }
            case "alta" -> {
                return ALTA;
            }
            case "critica"-> {
                return CRITICA;
            }
        }
        throw new IllegalArgumentException();
    }
}
