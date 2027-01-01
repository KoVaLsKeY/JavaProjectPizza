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
import org.example.javaprojectpizza.service.EmailVerificationService;
import org.springframework.mail.MailException;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final PasswordResetService passwordResetService;
    private final EmailVerificationService emailVerificationService;

    public AuthController(
            UserService userService,
            PasswordResetService passwordResetService,
            EmailVerificationService emailVerificationService
    ) {
        this.userService = userService;
        this.passwordResetService = passwordResetService;
        this.emailVerificationService = emailVerificationService;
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

        try {
            emailVerificationService.sendVerificationEmail(form.getEmail());
        } catch (MailException e) {
            redirectAttributes.addFlashAttribute(
                    "resendError",
                    "Účet bol vytvorený, ale overovací e-mail sa nepodarilo odoslať. Skúste to znova."
            );
            return "redirect:/auth/resend-verification";
        }

        redirectAttributes.addFlashAttribute("registerSuccess", true);
        return "redirect:/auth/login";
    }

    @GetMapping("/verify-email")
    public String showVerifyEmailPage(
            @RequestParam String token,
            Model model
    ) {
        model.addAttribute("token", token);
        return "auth/verify-email";
    }

    @PostMapping("/verify-email")
    public String verifyEmail(
            @RequestParam String token,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        try {
            emailVerificationService.verifyEmail(token);
        } catch (IllegalArgumentException e) {
            model.addAttribute("verificationError", "Odkaz na overenie e-mailu je neplatný alebo vypršal.");
            return "auth/verify-email";
        }

        redirectAttributes.addFlashAttribute("verificationSuccess", true);
        return "redirect:/auth/login";
    }

    @GetMapping("/resend-verification")
    public String showResendVerificationForm() {
        return "auth/resend-verification";
    }

    @PostMapping("/resend-verification")
    public String resendVerification(
            @RequestParam String email,
            RedirectAttributes redirectAttributes
    ) {
        try {
            emailVerificationService.sendVerificationEmail(email);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("resendError", e.getMessage());
            return "redirect:/auth/resend-verification";
        } catch (MailException e) {
            redirectAttributes.addFlashAttribute("resendError", "E-mail sa nepodarilo odoslať. Skúste to znova.");
            return "redirect:/auth/resend-verification";
        }

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Poslali sme vám e-mail s odkazom na overenie."
        );

        return "redirect:/auth/resend-verification";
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
