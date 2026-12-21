package com.joyfe.festivals.model;

public enum EventState {
    UPCOMING("Próximamente"),
    IN_PROGRESS("En progreso"),
    FINISHED("Finalizado");

    private final String label;

    EventState(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
