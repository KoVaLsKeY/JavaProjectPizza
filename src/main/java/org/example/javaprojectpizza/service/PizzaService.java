package org.example.javaprojectpizza.service;

import org.example.javaprojectpizza.dto.pizza.PizzaCardDto;
import org.example.javaprojectpizza.dto.pizza.PizzaDetailDto;
import org.example.javaprojectpizza.entity.Ingredient;
import org.example.javaprojectpizza.entity.Pizza;
import org.example.javaprojectpizza.entity.SizePrice;
import org.example.javaprojectpizza.entity.Tag;
import org.example.javaprojectpizza.repository.PizzaRepository;
import org.example.javaprojectpizza.repository.SizePriceRepository;
import org.example.javaprojectpizza.repository.TagRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.Collator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PizzaService {

    private final PizzaRepository pizzaRepository;
    private final SizePriceRepository sizePriceRepository;
    private final TagRepository tagRepository;

    public PizzaService(
        PizzaRepository pizzaRepository,
        SizePriceRepository sizePriceRepository,
        TagRepository tagRepository
    ) {
        this.pizzaRepository = pizzaRepository;
        this.sizePriceRepository = sizePriceRepository;
        this.tagRepository = tagRepository;
    }

    //The card price is the price of the selected size, or the lowest price when no size is selected.
    @Transactional(readOnly = true)
    public Page<PizzaCardDto> getMenuPage(
        String search,
        Long sizeId,
        List<Long> tagIds,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        String sort,
        int page,
        int pageSize
    ) {
        List<Pizza> pizzas = pizzaRepository.findByDeletedAtIsNullOrderByIdAsc();
        List<Long> pizzaIds = pizzas.stream().map(Pizza::getId).toList();

        Map<Long, List<SizePrice>> pricesByPizza = pizzaIds.isEmpty()
            ? Map.of()
            : sizePriceRepository.findByPizzaIdInOrderBySizeDiameterCmAsc(pizzaIds).stream()
            .filter(sp -> !sp.getSize().isDeleted())
            .filter(sp -> sizeId == null || sizeId.equals(sp.getSize().getId()))
            .collect(Collectors.groupingBy(sp -> sp.getPizza().getId()));

        String normalizedSearch = normalize(search);
        List<PizzaCardDto> cards = new ArrayList<>();

        for (Pizza pizza : pizzas) {
            Optional<SizePrice> cardPrice = pricesByPizza.getOrDefault(pizza.getId(), List.of()).stream()
                    .min(Comparator.comparing(SizePrice::getPrice));

            if (cardPrice.isEmpty()
                    || !matchesPrice(cardPrice.get().getPrice(), minPrice, maxPrice)
                    || !matchesTags(pizza, tagIds)
                    || !normalize(pizza.getName() + " " + pizza.getDescription()).contains(normalizedSearch)) {
                continue;
            }
            cards.add(toCard(pizza, cardPrice.get()));
        }

        sortCards(cards, sort);

        int lastPage = Math.max((cards.size() - 1) / pageSize, 0);
        int currentPage = Math.min(Math.max(page, 0), lastPage);
        int from = currentPage * pageSize;
        int to = Math.min(from + pageSize, cards.size());

        return new PageImpl<>(cards.subList(from, to), PageRequest.of(currentPage, pageSize), cards.size());
    }

    @Transactional(readOnly = true)
    public Optional<PizzaDetailDto> findDetailBySlug(String slug) {
        return pizzaRepository.findBySlugAndDeletedAtIsNull(slug)
                .map(pizza -> new PizzaDetailDto(
                        pizza.getSlug(),
                        pizza.getName(),
                        pizza.getDescription(),
                        pizza.getImageUrl(),
                        activeTagNames(pizza),
                        pizza.getIngredients().stream()
                                .filter(i -> !i.isDeleted())
                                .sorted(Comparator.comparing(Ingredient::getId))
                                .map(i -> new PizzaDetailDto.IngredientView(
                                        i.getName(),
                                        i.getDescription(),
                                        i.getImageUrl()
                                ))
                                .toList(),
                        sizePriceRepository.findByPizzaIdOrderBySizeDiameterCmAsc(pizza.getId()).stream()
                                .filter(sp -> !sp.getSize().isDeleted())
                                .map(sp -> new PizzaDetailDto.SizePriceView(
                                        sp.getSize().getId(),
                                        sp.getSize().getName(),
                                        sp.getSize().getDiameterCm(),
                                        sp.getPrice()
                                ))
                                .toList()
                ));
    }

    @Transactional(readOnly = true)
    public List<Tag> findAllActiveTags() {
        return tagRepository.findByDeletedAtIsNullOrderByIdAsc();
    }

    private PizzaCardDto toCard(Pizza pizza, SizePrice price) {
        return new PizzaCardDto(
            pizza.getId(),
            pizza.getSlug(),
            pizza.getName(),
            pizza.getDescription(),
            pizza.getImageUrl(),
            price.getPrice(),
            price.getSize().getName() + " (" + price.getSize().getDiameterCm() + " cm)",
            activeTagNames(pizza),
            pizza.getCreatedAt()
        );
    }

    private List<String> activeTagNames(Pizza pizza) {
        return pizza.getTags().stream()
            .filter(t -> !t.isDeleted())
            .sorted(Comparator.comparing(Tag::getId)) //Triedenie podľa id
            .map(Tag::getName)
            .toList();
    }

    private boolean matchesPrice(BigDecimal price, BigDecimal minPrice, BigDecimal maxPrice) {
        return (minPrice == null || price.compareTo(minPrice) >= 0)
                && (maxPrice == null || price.compareTo(maxPrice) <= 0);
    }

    private boolean matchesTags(Pizza pizza, List<Long> tagIds) {
        return tagIds.isEmpty()
                || pizza.getTags().stream().anyMatch(t -> !t.isDeleted() && tagIds.contains(t.getId()));
    }

    private void sortCards(List<PizzaCardDto> cards, String sort) {
        Comparator<PizzaCardDto> byName =
                Comparator.comparing(PizzaCardDto::name, Collator.getInstance(Locale.forLanguageTag("sk")));

        switch (sort) {
            case "price_asc" -> cards.sort(Comparator.comparing(PizzaCardDto::defaultPrice));
            case "price_desc" -> cards.sort(Comparator.comparing(PizzaCardDto::defaultPrice).reversed());
            case "name_asc" -> cards.sort(byName);
            case "name_desc" -> cards.sort(byName.reversed());
            case "newest" -> cards.sort(Comparator.comparing(PizzaCardDto::createdAt)
                    .thenComparing(PizzaCardDto::id)
                    .reversed());
            default -> {
                // already ordered by id
            }
        }
    }

    private String normalize(String text) {
        if (text == null) {
            return "";
        }
        return Normalizer.normalize(text.trim(), Normalizer.Form.NFD) //Rozdelí text a diakritiku
                .replaceAll("\\p{M}+", "") //Zmaže diakritiku
                .toLowerCase(Locale.ROOT); //Na malé písmena nezávisle od locale
    }
}