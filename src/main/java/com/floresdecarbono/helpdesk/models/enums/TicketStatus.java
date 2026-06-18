package com.floresdecarbono.helpdesk.models.enums;

public enum TicketStatus {
    ABERTO("aberto"),
    EM_ATENDIMENTO("em atendimento"),
    PENDENTE("pendente"),
    RESOLVIDO("resolvido"),
    CANCELADO("cancelado");

    private String value;
    TicketStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static TicketStatus setValue(String value) {
        switch (value.toLowerCase()) {
            case "aberto" -> {
                return ABERTO;
            }
            case "em atendimento" -> {
                return EM_ATENDIMENTO;
            }
            case "pendente" -> {
                return PENDENTE;
            }
            case "resolvido" -> {
                return RESOLVIDO;
            }
            case "cancelado" -> {
                return CANCELADO;
            }
        }
        throw new IllegalArgumentException();
    }
}
