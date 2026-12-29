package org.example.javaprojectpizza.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegistrationForm {
    @NotBlank(message = "Meno je povinné.")
    private String firstName;

    @NotBlank(message = "Priezvisko je povinné.")
    private String lastName;

    @NotBlank(message = "Email je povinný.")
    @Email(message = "Email nemá správny formát.")
    private String email;

    @NotBlank(message = "Heslo je povinné.")
    @Size(min = 8, max = 72, message = "Heslo musí obsahovať 8 až 72 znakov.")
    @Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z0-9\\s])\\S+$",
        message = "Heslo musí obsahovať aspoň jedno veľké písmeno, malé písmeno, číslicu a špeciálny znak."
    )
    private String password;

    @NotBlank(message = "Potvrdenie hesla je povinné.")
    private String confirmPassword;

    @NotBlank(message = "Telefónne číslo je povinné.")
    @Pattern(
        regexp = "^\\+[1-9][0-9]{7,14}$",
        message = "Telefónne číslo musí byť v medzinárodnom formáte, napr. +421912345678."
    )
    private String phone;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}