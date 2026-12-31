package org.example.javaprojectpizza.dto.manager;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class PizzaForm {

    private Long id;

    @NotBlank(message = "Názov pizze je povinný.")
    @Size(max = 100, message = "Názov pizze môže mať najviac 100 znakov.")
    private String name;

    @NotBlank(message = "Popis / recept pizze je povinný.")
    @Size(max = 255, message = "Popis môže mať najviac 255 znakov.")
    private String description;

    @Size(max = 255, message = "URL obrázka môže mať najviac 255 znakov.")
    private String imageUrl;

    private Set<Long> ingredientIds = new HashSet<>();

    private Set<Long> tagIds = new HashSet<>();

    private Map<Long, BigDecimal> pricesBySizeId = new HashMap<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Set<Long> getIngredientIds() {
        return ingredientIds;
    }

    public void setIngredientIds(Set<Long> ingredientIds) {
        this.ingredientIds = ingredientIds != null ? ingredientIds : new HashSet<>();
    }

    public Set<Long> getTagIds() {
        return tagIds;
    }

    public void setTagIds(Set<Long> tagIds) {
        this.tagIds = tagIds != null ? tagIds : new HashSet<>();
    }

    public Map<Long, BigDecimal> getPricesBySizeId() {
        return pricesBySizeId;
    }

    public void setPricesBySizeId(Map<Long, BigDecimal> pricesBySizeId) {
        this.pricesBySizeId = pricesBySizeId != null ? pricesBySizeId : new HashMap<>();
    }
}
