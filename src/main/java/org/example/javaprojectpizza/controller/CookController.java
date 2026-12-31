package org.example.javaprojectpizza.controller;

import org.example.javaprojectpizza.config.UserPrincipal;
import org.example.javaprojectpizza.enums.OrderStatusType;
import org.example.javaprojectpizza.service.StaffOrderService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cook")
public class CookController {

    private final StaffOrderService staffOrderService;

    public CookController(StaffOrderService staffOrderService) {
        this.staffOrderService = staffOrderService;
    }

    @GetMapping
    public String dashboard(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("newOrders", staffOrderService.findNewOrdersForCook());
        model.addAttribute("myOrders", staffOrderService.findOrdersForCook(principal.getId()));
        model.addAttribute("allowedStatuses", staffOrderService.getAllowedCookStatuses());
        return "cook/orders";
    }

    @PostMapping("/orders/{id}/accept")
    public String acceptOrder(@PathVariable Long id,
                              @AuthenticationPrincipal UserPrincipal principal,
                              RedirectAttributes redirectAttributes) {
        try {
            staffOrderService.acceptOrderByCook(id, principal.getId());
            redirectAttributes.addFlashAttribute("successMessage", "Objednávka #" + id + " bola prijatá.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/cook";
    }

    @PostMapping("/orders/{id}/status")
    public String updateOrderStatus(@PathVariable Long id,
                                    @RequestParam OrderStatusType status,
                                    @AuthenticationPrincipal UserPrincipal principal,
                                    RedirectAttributes redirectAttributes) {
        try {
            staffOrderService.updateOrderStatusByCook(id, principal.getId(), status);
            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Stav objednávky #" + id + " bol zmenený na: " + status.getLabel() + "."
            );
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/cook";
    }
}
