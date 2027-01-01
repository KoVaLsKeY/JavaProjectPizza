package org.example.javaprojectpizza.controller;

import org.example.javaprojectpizza.dto.pizza.PizzaCardDto;
import org.example.javaprojectpizza.service.PizzaService;
import org.example.javaprojectpizza.service.SizeService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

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
    public String home(
        @RequestParam(name = "search", required = false) String search,
        @RequestParam(name = "sizeId", required = false) Long sizeId,
        @RequestParam(name = "tagIds", required = false) List<Long> tagIds,
        @RequestParam(name = "minPrice", required = false) BigDecimal minPrice,
        @RequestParam(name = "maxPrice", required = false) BigDecimal maxPrice,
        @RequestParam(name = "sort", defaultValue = "default") String sort,
        @RequestParam(name = "page", defaultValue = "0") int page,
        Model model
    ) {

        List<Long> selectedTagIds = tagIds != null ? tagIds : List.of();

        Page<PizzaCardDto> pizzaPage = pizzaService.getMenuPage(
                search, sizeId, selectedTagIds, minPrice, maxPrice, sort, page, PAGE_SIZE);

        model.addAttribute("pizzas", pizzaPage.getContent());
        model.addAttribute("pizzaPage", pizzaPage);
        model.addAttribute("sizes", sizeService.findAllActive());
        model.addAttribute("tags", pizzaService.findAllActiveTags());
        model.addAttribute("search", search);
        model.addAttribute("selectedSizeId", sizeId);
        model.addAttribute("selectedTagIds", selectedTagIds);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("sort", sort);

        return "pages/index";
    }

    @GetMapping("/pizza/{slug}")
    public String pizzaDetail(@PathVariable("slug") String slug, Model model) {
        model.addAttribute("pizza", pizzaService.findDetailBySlug(slug)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pizza nebola nájdená.")));
        return "pages/pizza-detail";
    }
}