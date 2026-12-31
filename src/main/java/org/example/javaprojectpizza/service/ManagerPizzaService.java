package org.example.javaprojectpizza.service;

import org.example.javaprojectpizza.dto.manager.ManagerPizzaDto;
import org.example.javaprojectpizza.dto.manager.PizzaForm;
import org.example.javaprojectpizza.entity.Ingredient;
import org.example.javaprojectpizza.entity.Pizza;
import org.example.javaprojectpizza.entity.Size;
import org.example.javaprojectpizza.entity.SizePrice;
import org.example.javaprojectpizza.entity.Tag;
import org.example.javaprojectpizza.repository.IngredientRepository;
import org.example.javaprojectpizza.repository.PizzaRepository;
import org.example.javaprojectpizza.repository.SizePriceRepository;
import org.example.javaprojectpizza.repository.SizeRepository;
import org.example.javaprojectpizza.repository.TagRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.Normalizer;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ManagerPizzaService {

    private final PizzaRepository pizzaRepository;
    private final IngredientRepository ingredientRepository;
    private final TagRepository tagRepository;
    private final SizeRepository sizeRepository;
    private final SizePriceRepository sizePriceRepository;

    public ManagerPizzaService(PizzaRepository pizzaRepository,
                               IngredientRepository ingredientRepository,
                               TagRepository tagRepository,
                               SizeRepository sizeRepository,
                               SizePriceRepository sizePriceRepository) {
        this.pizzaRepository = pizzaRepository;
        this.ingredientRepository = ingredientRepository;
        this.tagRepository = tagRepository;
        this.sizeRepository = sizeRepository;
        this.sizePriceRepository = sizePriceRepository;
    }

    @Transactional(readOnly = true)
    public List<ManagerPizzaDto> findAllPizzas() {
        List<Pizza> pizzas = pizzaRepository.findAllByOrderByIdAsc();
        if (pizzas.isEmpty()) {
            return List.of();
        }

        List<Long> pizzaIds = pizzas.stream().map(Pizza::getId).toList();
        Map<Long, List<ManagerPizzaDto.SizePriceView>> pricesByPizza = sizePriceRepository
                .findByPizzaIdInOrderBySizeDiameterCmAsc(pizzaIds)
                .stream()
                .collect(Collectors.groupingBy(
                        sp -> sp.getPizza().getId(),
                        Collectors.mapping(
                                sp -> new ManagerPizzaDto.SizePriceView(
                                        sp.getSize().getName(),
                                        sp.getSize().getDiameterCm(),
                                        sp.getPrice()
                                ),
                                Collectors.toList()
                        )
                ));

        return pizzas.stream()
                .map(pizza -> new ManagerPizzaDto(
                        pizza.getId(),
                        pizza.getSlug(),
                        pizza.getName(),
                        pizza.getDescription(),
                        pizza.getImageUrl(),
                        pizza.isDeleted(),
                        pizza.getIngredients().stream()
                                .filter(i -> !i.isDeleted())
                                .sorted(Comparator.comparing(Ingredient::getName))
                                .map(Ingredient::getName)
                                .toList(),
                        pizza.getTags().stream()
                                .filter(t -> !t.isDeleted())
                                .sorted(Comparator.comparing(Tag::getId))
                                .map(Tag::getName)
                                .toList(),
                        pricesByPizza.getOrDefault(pizza.getId(), List.of())
                ))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<Ingredient> findAllActiveIngredients() {
        return ingredientRepository.findByDeletedAtIsNullOrderByNameAsc();
    }

    @Transactional(readOnly = true)
    public List<Tag> findAllActiveTags() {
        return tagRepository.findByDeletedAtIsNullOrderByIdAsc();
    }

    @Transactional(readOnly = true)
    public List<Size> findAllActiveSizes() {
        return sizeRepository.findByDeletedAtIsNullOrderByDiameterCmAsc();
    }

    @Transactional(readOnly = true)
    public PizzaForm findPizzaForm(Long id) {
        Pizza pizza = pizzaRepository.findWithDetailsById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pizza s ID " + id + " nebola nájdená."));

        List<SizePrice> sizePrices = sizePriceRepository.findByPizzaIdOrderBySizeDiameterCmAsc(id);

        PizzaForm form = new PizzaForm();
        form.setId(pizza.getId());
        form.setName(pizza.getName());
        form.setDescription(pizza.getDescription());
        form.setImageUrl(pizza.getImageUrl());
        form.setIngredientIds(pizza.getIngredients().stream()
                .filter(i -> !i.isDeleted())
                .map(Ingredient::getId)
                .collect(Collectors.toSet()));
        form.setTagIds(pizza.getTags().stream()
                .filter(t -> !t.isDeleted())
                .map(Tag::getId)
                .collect(Collectors.toSet()));

        Map<Long, BigDecimal> pricesMap = new LinkedHashMap<>();
        for (SizePrice sp : sizePrices) {
            pricesMap.put(sp.getSize().getId(), sp.getPrice());
        }
        form.setPricesBySizeId(pricesMap);
        return form;
    }

    @Transactional
    public void createPizza(PizzaForm form) {
        validatePrices(form.getPricesBySizeId());

        Pizza pizza = new Pizza();
        pizza.setName(form.getName().trim());
        pizza.setDescription(form.getDescription().trim());
        pizza.setImageUrl(normalizeImageUrl(form.getImageUrl()));
        pizza.setSlug(generateUniqueSlug(form.getName(), null));

        applyIngredientsAndTags(pizza, form);
        Pizza saved = pizzaRepository.saveAndFlush(pizza);
        syncSizePrices(saved, form.getPricesBySizeId());
    }

    @Transactional
    public void updatePizza(Long id, PizzaForm form) {
        validatePrices(form.getPricesBySizeId());

        Pizza pizza = pizzaRepository.findWithDetailsById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pizza s ID " + id + " nebola nájdená."));

        String trimmedName = form.getName().trim();
        pizza.setName(trimmedName);
        pizza.setSlug(generateUniqueSlug(trimmedName, pizza.getId()));
        pizza.setDescription(form.getDescription().trim());
        pizza.setImageUrl(normalizeImageUrl(form.getImageUrl()));

        applyIngredientsAndTags(pizza, form);
        pizzaRepository.save(pizza);
        syncSizePrices(pizza, form.getPricesBySizeId());
    }

    @Transactional
    public void softDeletePizza(Long id) {
        Pizza pizza = pizzaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pizza s ID " + id + " nebola nájdená."));
        pizza.softDelete();
        pizzaRepository.save(pizza);
    }

    @Transactional
    public void restorePizza(Long id) {
        Pizza pizza = pizzaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pizza s ID " + id + " nebola nájdená."));
        pizza.restore();
        pizzaRepository.save(pizza);
    }

    private void applyIngredientsAndTags(Pizza pizza, PizzaForm form) {
        Set<Ingredient> ingredients = form.getIngredientIds() != null && !form.getIngredientIds().isEmpty()
                ? new HashSet<>(ingredientRepository.findAllById(form.getIngredientIds()))
                : new HashSet<>();
        pizza.setIngredients(ingredients);

        Set<Tag> tags = form.getTagIds() != null && !form.getTagIds().isEmpty()
                ? new HashSet<>(tagRepository.findAllById(form.getTagIds()))
                : new HashSet<>();
        pizza.setTags(tags);
    }

    private void validatePrices(Map<Long, BigDecimal> pricesBySizeId) {
        if (pricesBySizeId == null || pricesBySizeId.isEmpty()) {
            throw new IllegalArgumentException("Zadajte cenu aspoň pre jednu veľkosť pizze.");
        }

        boolean hasAtLeastOnePrice = false;
        for (BigDecimal price : pricesBySizeId.values()) {
            if (price == null) {
                continue;
            }
            if (price.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Cena pizze musí byť väčšia ako 0 €.");
            }
            hasAtLeastOnePrice = true;
        }

        if (!hasAtLeastOnePrice) {
            throw new IllegalArgumentException("Zadajte cenu aspoň pre jednu veľkosť pizze.");
        }
    }

    private void syncSizePrices(Pizza pizza, Map<Long, BigDecimal> pricesBySizeId) {
        Map<Long, SizePrice> existing = sizePriceRepository.findByPizzaIdOrderBySizeDiameterCmAsc(pizza.getId())
                .stream()
                .collect(Collectors.toMap(sp -> sp.getSize().getId(), sp -> sp));

        for (Map.Entry<Long, BigDecimal> entry : pricesBySizeId.entrySet()) {
            Long sizeId = entry.getKey();
            BigDecimal price = entry.getValue();
            SizePrice current = existing.get(sizeId);

            if (price == null) {
                if (current != null) {
                    sizePriceRepository.delete(current);
                }
                continue;
            }

            if (current != null) {
                current.setPrice(price);
                sizePriceRepository.save(current);
            } else {
                Size size = sizeRepository.findById(sizeId)
                        .orElseThrow(() -> new IllegalArgumentException("Veľkosť s ID " + sizeId + " nebola nájdená."));
                sizePriceRepository.save(new SizePrice(pizza, size, price));
            }
        }
    }

    private String normalizeImageUrl(String imageUrl) {
        if (imageUrl == null || imageUrl.trim().isEmpty()) {
            return null;
        }
        return imageUrl.trim();
    }

    private String generateUniqueSlug(String name, Long excludePizzaId) {
        String lower = name.trim().toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lower.length(); i++) {
            char ch = lower.charAt(i);
            if (Character.UnicodeBlock.of(ch) == Character.UnicodeBlock.CYRILLIC) {
                sb.append(ch);
            } else {
                String decomposed = Normalizer.normalize(String.valueOf(ch), Normalizer.Form.NFD)
                        .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
                sb.append(decomposed);
            }
        }

        String normalized = sb.toString()
                .replaceAll("[^\\p{L}0-9]+", "-")
                .replaceAll("^-|-$", "");
        if (normalized.isEmpty()) {
            normalized = "pizza";
        }
        if (normalized.length() > 38) {
            normalized = normalized.substring(0, 38);
        }
        String candidate = normalized;
        int suffix = 2;
        while (slugExists(candidate, excludePizzaId)) {
            candidate = normalized + "-" + suffix++;
        }
        return candidate;
    }

    private boolean slugExists(String slug, Long excludePizzaId) {
        if (excludePizzaId == null) {
            return pizzaRepository.existsBySlug(slug);
        }
        return pizzaRepository.existsBySlugAndIdNot(slug, excludePizzaId);
    }
}
