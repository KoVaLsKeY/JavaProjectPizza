package org.example.javaprojectpizza.enums;

public enum OrderStatusType {
    NEW("Nová"),
    CONFIRMED("Potvrdená"),
    COOKING("Pripravuje sa"),
    READY("Pripravená"),
    DELIVERING("Doručuje sa"),
    DELIVERED("Doručená"),
    CANCELLED("Zrušená");

    private final String label;

    OrderStatusType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
