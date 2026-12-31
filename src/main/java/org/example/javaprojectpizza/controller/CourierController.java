package org.example.javaprojectpizza.controller;

import org.example.javaprojectpizza.config.UserPrincipal;
import org.example.javaprojectpizza.service.StaffOrderService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/courier")
public class CourierController {

    private final StaffOrderService staffOrderService;

    public CourierController(StaffOrderService staffOrderService) {
        this.staffOrderService = staffOrderService;
    }

    @GetMapping
    public String dashboard(@AuthenticationPrincipal UserPrincipal principal, Model model) {
        model.addAttribute("readyOrders", staffOrderService.findReadyOrdersForCourier());
        model.addAttribute("activeDeliveries", staffOrderService.findActiveDeliveriesForCourier(principal.getId()));
        model.addAttribute("deliveredOrders", staffOrderService.findDeliveredOrdersForCourier(principal.getId()));
        return "courier/orders";
    }

    @PostMapping("/orders/{id}/take")
    public String takeOrder(@PathVariable Long id,
                            @AuthenticationPrincipal UserPrincipal principal,
                            RedirectAttributes redirectAttributes) {
        try {
            staffOrderService.takeOrderByCourier(id, principal.getId());
            redirectAttributes.addFlashAttribute("successMessage", "Prevzali ste objednávku #" + id + " na doručenie.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/courier";
    }

    @PostMapping("/orders/{id}/deliver")
    public String markDelivered(@PathVariable Long id,
                                @AuthenticationPrincipal UserPrincipal principal,
                                RedirectAttributes redirectAttributes) {
        try {
            staffOrderService.markOrderDelivered(id, principal.getId());
            redirectAttributes.addFlashAttribute("successMessage", "Objednávka #" + id + " bola označená ako doručená.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/courier";
    }
}
