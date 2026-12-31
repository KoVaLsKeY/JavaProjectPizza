package org.example.javaprojectpizza.controller;

import jakarta.validation.Valid;
import org.example.javaprojectpizza.dto.auth.RegistrationForm;
import org.example.javaprojectpizza.dto.auth.ResetPasswordForm;
import org.example.javaprojectpizza.exception.EmailAlreadyExistsException;
import org.example.javaprojectpizza.exception.PasswordMismatchException;
import org.example.javaprojectpizza.service.PasswordResetService;
import org.example.javaprojectpizza.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final PasswordResetService passwordResetService;

    public AuthController(
            UserService userService,
            PasswordResetService passwordResetService
    ) {
        this.userService = userService;
        this.passwordResetService = passwordResetService;
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("registrationForm", new RegistrationForm());
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("registrationForm") RegistrationForm form,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "auth/register";
        }

        try {
            userService.register(form);
        } catch (PasswordMismatchException e) {
            bindingResult.rejectValue("confirmPassword", "password.mismatch", e.getMessage());
            return "auth/register";
        } catch (EmailAlreadyExistsException e) {
            bindingResult.rejectValue("email", "email.exists", e.getMessage());
            return "auth/register";
        }

        redirectAttributes.addFlashAttribute("registerSuccess", true);
        return "redirect:/auth/login";
    }

    @GetMapping("/forgot-password")
    public String showForgotPasswordForm() {
        return "auth/forgot-password";
    }

    @PostMapping("/forgot-password")
    public String forgotPassword(
            @RequestParam String email,
            RedirectAttributes redirectAttributes
    ) {
        try {
            passwordResetService.sendPasswordResetEmail(email);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("resetError", e.getMessage());
            return "redirect:/auth/forgot-password";
        }

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Poslali sme vám mail s pokynmi na obnovenie hesla"
        );

        return "redirect:/auth/forgot-password";
    }

    @GetMapping("/reset-password")
    public String showResetPasswordForm(
            @RequestParam String token,
            Model model
    ) {
        ResetPasswordForm form = new ResetPasswordForm();
        form.setToken(token);

        model.addAttribute("resetPasswordForm", form);
        return "auth/reset-password";
    }

    @PostMapping("/reset-password")
    public String resetPassword(
            @Valid @ModelAttribute ResetPasswordForm form,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("token", form.getToken());
            return "auth/reset-password";
        }

        if (!form.getPassword().equals(form.getConfirmPassword())) {
            model.addAttribute("token", form.getToken());
            model.addAttribute("resetError", "Heslá sa nezhodujú.");
            return "auth/reset-password";
        }

        try {
            passwordResetService.resetPassword(form.getToken(), form.getPassword());
        } catch (IllegalArgumentException e) {
            model.addAttribute("token", form.getToken());
            model.addAttribute("resetError", "Odkaz na obnovenie hesla je neplatný alebo vypršal.");
            return "auth/reset-password";
        }

        return "redirect:/auth/login";
    }
}
