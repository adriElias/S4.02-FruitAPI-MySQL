package cat.itacademy.s04.t02.n02.fruit_api_MySQL.fruit.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class FruitDTO {
    private Long id;

    @NotBlank(message = "Name must not be blank")
    private String name;

    @Positive(message = "Weight must be positive")
    private int weightInKilos;

    @NotNull(message = "ProviderId is required")
    private Long providerId;

    public FruitDTO() { }

    public FruitDTO(Long id, String name, int weightInKilos, Long providerId) {
        this.id = id;
        this.name = name;
        this.weightInKilos = weightInKilos;
        this.providerId = providerId;
    }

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

    public int getWeightInKilos() {
        return weightInKilos;
    }

    public void setWeightInKilos(int weightInKilos) {
        this.weightInKilos = weightInKilos;
    }

    public Long getProviderId() {
        return providerId;
    }

    public void setProviderId(Long providerId) {
        this.providerId = providerId;
    }
}
