package org.example.javaprojectpizza.enums;

public enum UserRole {
    CUSTOMER("Zákazník"),
    COURIER("Kuriér"),
    COOK("Kuchár"),
    MANAGER("Manažer");

    private final String label;

    UserRole(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
