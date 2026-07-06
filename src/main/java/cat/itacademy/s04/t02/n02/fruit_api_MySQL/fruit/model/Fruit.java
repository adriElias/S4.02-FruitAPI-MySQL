package cat.itacademy.s04.t02.n02.fruit_api_MySQL.fruit.model;

import cat.itacademy.s04.t02.n02.fruit_api_MySQL.provider.model.Provider;
import jakarta.persistence.*;


@Entity
public class Fruit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int weightInKilos;

    @ManyToOne
    @JoinColumn(name = "provider_id")
    private Provider provider;

    public Fruit() { }

    public Fruit(Long id, String name, int weightInKilos, Provider provider) {
        this.id = id;
        this.name = name;
        this.weightInKilos = weightInKilos;
        this.provider = provider;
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

    public Provider getProvider() {
        return provider;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }
}
