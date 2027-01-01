package org.example.javaprojectpizza.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.example.javaprojectpizza.entity.User;

public class ProfileForm {

    @NotBlank(message = "Meno je povinné.")
    @Size(max = 45, message = "Meno môže mať najviac 45 znakov.")
    private String firstName;

    @NotBlank(message = "Priezvisko je povinné.")
    @Size(max = 60, message = "Priezvisko môže mať najviac 60 znakov.")
    private String lastName;

    @NotBlank(message = "Telefónne číslo je povinné.")
    @Pattern(
            regexp = "^\\+[1-9][0-9]{7,14}$",
            message = "Telefónne číslo musí byť v medzinárodnom formáte, napr. +421912345678."
    )
    private String phone;

    @Size(max = 255, message = "Adresa môže mať najviac 255 znakov.")
    private String address;

    public static ProfileForm from(User user) {
        ProfileForm form = new ProfileForm();
        form.setFirstName(user.getFirstName());
        form.setLastName(user.getLastName());
        form.setPhone(user.getPhoneNumber());
        form.setAddress(user.getAddress());
        return form;
    }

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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}