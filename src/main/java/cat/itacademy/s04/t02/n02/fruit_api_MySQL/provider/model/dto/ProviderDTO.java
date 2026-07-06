package cat.itacademy.s04.t02.n02.fruit_api_MySQL.provider.model.dto;

import jakarta.validation.constraints.NotBlank;

public class ProviderDTO {
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotBlank(message = "Country cannot be empty")
    private String country;

    public ProviderDTO() {}

    public ProviderDTO(Long id, String name, String country) {
        this.id = id;
        this.name = name;
        this.country = country;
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
