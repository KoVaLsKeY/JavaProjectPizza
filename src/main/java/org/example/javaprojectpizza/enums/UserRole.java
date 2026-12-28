package org.example.javaprojectpizza.enums;

public enum UserRole {
    USER("user", "ROLE_USER", "Zákazník"),
    COURIER("courier", "ROLE_COURIER", "Kuriér"),
    COOK("cook", "ROLE_COOK", "Kuchár"),
    ADMIN("admin", "ROLE_ADMIN", "Administrátor");

    private final String dbValue;
    private final String securityRole;
    private final String label;

    UserRole(String dbValue, String securityRole, String label) {
        this.dbValue = dbValue;
        this.securityRole = securityRole;
        this.label = label;
    }

    public String getDbValue() {
        return dbValue;
    }

    public String getSecurityRole() {
        return securityRole;
    }

    public String getLabel() {
        return label;
    }

    public static UserRole fromDbValue(String value) {
        if (value == null) {
            return null;
        }
        for (UserRole role : values()) {
            if (role.dbValue.equalsIgnoreCase(value)) {
                return role;
            }
        }
        throw new IllegalArgumentException("Neznáma rola v databáze: " + value);
    }
}
