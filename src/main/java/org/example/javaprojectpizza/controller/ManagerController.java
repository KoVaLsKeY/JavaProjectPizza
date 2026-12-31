package org.example.javaprojectpizza.controller;

import jakarta.validation.Valid;
import org.example.javaprojectpizza.config.UserPrincipal;
import org.example.javaprojectpizza.dto.manager.PizzaForm;
import org.example.javaprojectpizza.enums.UserRole;
import org.example.javaprojectpizza.service.ManagerPizzaService;
import org.example.javaprojectpizza.service.ManagerUserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/manager")
public class ManagerController {

    private final ManagerPizzaService managerPizzaService;
    private final ManagerUserService managerUserService;

    public ManagerController(ManagerPizzaService managerPizzaService,
                             ManagerUserService managerUserService) {
        this.managerPizzaService = managerPizzaService;
        this.managerUserService = managerUserService;
    }

    @GetMapping
    public String dashboard() {
        return "redirect:/manager/pizzas";
    }

    @GetMapping("/pizzas")
    public String listPizzas(Model model) {
        model.addAttribute("activeTab", "pizzas");
        model.addAttribute("pizzas", managerPizzaService.findAllPizzas());
        return "manager/pizzas";
    }

    @GetMapping("/pizzas/new")
    public String showCreatePizzaForm(Model model) {
        model.addAttribute("activeTab", "pizzas");
        model.addAttribute("isEdit", false);
        model.addAttribute("pizzaForm", new PizzaForm());
        populatePizzaFormOptions(model);
        return "manager/pizza-form";
    }

    @PostMapping("/pizzas")
    public String createPizza(@Valid @ModelAttribute("pizzaForm") PizzaForm form,
                              BindingResult bindingResult,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("activeTab", "pizzas");
            model.addAttribute("isEdit", false);
            populatePizzaFormOptions(model);
            return "manager/pizza-form";
        }

        try {
            managerPizzaService.createPizza(form);
        } catch (IllegalArgumentException e) {
            model.addAttribute("activeTab", "pizzas");
            model.addAttribute("isEdit", false);
            model.addAttribute("formError", e.getMessage());
            populatePizzaFormOptions(model);
            return "manager/pizza-form";
        }

        redirectAttributes.addFlashAttribute("successMessage", "Nová pizza bola úspešne vytvorená.");
        return "redirect:/manager/pizzas";
    }

    @GetMapping("/pizzas/{id}/edit")
    public String showEditPizzaForm(@PathVariable Long id,
                                    Model model,
                                    RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute("pizzaForm", managerPizzaService.findPizzaForm(id));
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/manager/pizzas";
        }

        model.addAttribute("activeTab", "pizzas");
        model.addAttribute("isEdit", true);
        populatePizzaFormOptions(model);
        return "manager/pizza-form";
    }

    @PostMapping("/pizzas/{id}")
    public String updatePizza(@PathVariable Long id,
                              @Valid @ModelAttribute("pizzaForm") PizzaForm form,
                              BindingResult bindingResult,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        form.setId(id);

        if (bindingResult.hasErrors()) {
            model.addAttribute("activeTab", "pizzas");
            model.addAttribute("isEdit", true);
            populatePizzaFormOptions(model);
            return "manager/pizza-form";
        }

        try {
            managerPizzaService.updatePizza(id, form);
        } catch (IllegalArgumentException e) {
            model.addAttribute("activeTab", "pizzas");
            model.addAttribute("isEdit", true);
            model.addAttribute("formError", e.getMessage());
            populatePizzaFormOptions(model);
            return "manager/pizza-form";
        }

        redirectAttributes.addFlashAttribute("successMessage", "Recept a údaje pizze boli aktualizované.");
        return "redirect:/manager/pizzas";
    }

    @PostMapping("/pizzas/{id}/delete")
    public String softDeletePizza(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            managerPizzaService.softDeletePizza(id);
            redirectAttributes.addFlashAttribute("successMessage", "Pizza bola skrytá z ponuky.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/manager/pizzas";
    }

    @PostMapping("/pizzas/{id}/restore")
    public String restorePizza(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            managerPizzaService.restorePizza(id);
            redirectAttributes.addFlashAttribute("successMessage", "Pizza bola obnovená v ponuke.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/manager/pizzas";
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("activeTab", "users");
        model.addAttribute("users", managerUserService.findAllActiveUsers());
        model.addAttribute("assignableRoles", managerUserService.getAssignableRoles());
        return "manager/users";
    }

    @PostMapping("/users/{id}/role")
    public String updateUserRole(@PathVariable Long id,
                                 @RequestParam UserRole role,
                                 @AuthenticationPrincipal UserPrincipal principal,
                                 RedirectAttributes redirectAttributes) {
        try {
            managerUserService.updateUserRole(id, role, principal.getId());
            redirectAttributes.addFlashAttribute("successMessage", "Rola používateľa bola úspešne zmenená.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/manager/users";
    }

    private void populatePizzaFormOptions(Model model) {
        model.addAttribute("ingredients", managerPizzaService.findAllActiveIngredients());
        model.addAttribute("tags", managerPizzaService.findAllActiveTags());
        model.addAttribute("sizes", managerPizzaService.findAllActiveSizes());
    }
}
