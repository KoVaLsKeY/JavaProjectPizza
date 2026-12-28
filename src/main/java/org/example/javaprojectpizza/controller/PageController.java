package org.example.javaprojectpizza.controller;

import org.example.javaprojectpizza.dto.pizza.PizzaCardDto;
import org.example.javaprojectpizza.service.PizzaService;
import org.example.javaprojectpizza.service.SizeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Controller
public class PageController {

    private static final int PAGE_SIZE = 6;

    private final PizzaService pizzaService;
    private final SizeService sizeService;

    public PageController(PizzaService pizzaService,
                          SizeService sizeService) {
        this.pizzaService = pizzaService;
        this.sizeService = sizeService;
    }

    @GetMapping("/")
    public String home(@RequestParam(required = false) String search,
                       @RequestParam(required = false) Long sizeId,
                       @RequestParam(required = false) BigDecimal minPrice,
                       @RequestParam(required = false) BigDecimal maxPrice,
                       @RequestParam(defaultValue = "default") String sort,
                       @RequestParam(defaultValue = "0") int page,
                       Model model) {

        Sort sortSpec = switch (sort) {
            case "name_asc" -> Sort.by(Sort.Direction.ASC, "name");
            case "name_desc" -> Sort.by(Sort.Direction.DESC, "name");
            case "newest" -> Sort.by(Sort.Direction.DESC, "createdAt").and(Sort.by(Sort.Direction.DESC, "id"));
            default -> Sort.by(Sort.Direction.ASC, "id");
        };

        int safePage = Math.max(page, 0);
        Pageable pageable = PageRequest.of(safePage, PAGE_SIZE, sortSpec);

        Page<PizzaCardDto> pizzaPage = pizzaService.findMenuPage(search, sizeId, minPrice, maxPrice, pageable);

        model.addAttribute("pizzas", pizzaPage.getContent());
        model.addAttribute("pizzaPage", pizzaPage);
        model.addAttribute("sizes", sizeService.findAllActive());
        model.addAttribute("search", search);
        model.addAttribute("selectedSizeId", sizeId);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("sort", sort);

        return "pages/index";
    }

    @GetMapping("/login")
    public String login() {
        return "pages/login";
    }

    @GetMapping("/register")
    public String register() {
        return "pages/register";
    }
}
