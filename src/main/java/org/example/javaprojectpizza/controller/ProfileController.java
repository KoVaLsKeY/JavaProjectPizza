package org.example.javaprojectpizza.controller;

import jakarta.validation.Valid;
import org.example.javaprojectpizza.config.UserPrincipal;
import org.example.javaprojectpizza.dto.user.ProfileForm;
import org.example.javaprojectpizza.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    private final UserService userService;

    public ProfileController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String showProfileForm(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("profileForm", userService.findProfileForm(principal.getId()));
        model.addAttribute("email", principal.getEmail());
        return "profile/edit";
    }

    @PostMapping
    public String updateProfile(@Valid @ModelAttribute("profileForm") ProfileForm form,
                                BindingResult bindingResult,
                                @AuthenticationPrincipal UserPrincipal principal,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("email", principal.getEmail());
            return "profile/edit";
        }

        userService.updateProfile(principal.getId(), form);

        redirectAttributes.addFlashAttribute("successMessage", "Údaje profilu boli uložené.");
        return "redirect:/profile";
    }
}