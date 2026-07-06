package cat.itacademy.s04.t02.n02.fruit_api_MySQL.fruit.services;


import cat.itacademy.s04.t02.n02.fruit_api_MySQL.exception.FruitNotFoundException;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.fruit.model.Fruit;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.fruit.model.dto.FruitDTO;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.fruit.repository.FruitRepository;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.provider.model.Provider;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.provider.repository.ProviderRepository;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.exception.ProviderNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class FruitService {

    private final FruitRepository fruitRepository;
    private final ProviderRepository providerRepository;

    public FruitService(FruitRepository fruitRepository, ProviderRepository providerRepository) {
        this.fruitRepository = fruitRepository;
        this.providerRepository = providerRepository;
    }

    public FruitDTO createFruit(FruitDTO fruitDTO) {

        Provider provider = providerRepository.findById(fruitDTO.getProviderId())
                .orElseThrow(() -> new ProviderNotFoundException("Provider not found"));

        Fruit fruit = new Fruit();
        fruit.setName(fruitDTO.getName());
        fruit.setWeightInKilos(fruitDTO.getWeightInKilos());
        fruit.setProvider(provider);

        Fruit saved = fruitRepository.save(fruit);

        FruitDTO response = new FruitDTO();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setWeightInKilos(saved.getWeightInKilos());
        response.setProviderId(provider.getId());

        return response;
    }

    public List<FruitDTO> getFruitsByProviderId(Long providerId) {

        Provider provider = providerRepository.findById(providerId)
                .orElseThrow(() -> new ProviderNotFoundException("Provider not found"));

        List<Fruit> fruits = fruitRepository.findByProviderId(providerId);

        return fruits.stream().map(fruit -> {
            FruitDTO fruitDTO = new FruitDTO();
            fruitDTO.setId(fruit.getId());
            fruitDTO.setName(fruit.getName());
            fruitDTO.setWeightInKilos(fruit.getWeightInKilos());
            fruitDTO.setProviderId(providerId);
            return fruitDTO;
        }).toList();
    }

    public List<FruitDTO> getAllFruits() {
        return fruitRepository.findAll()
                .stream()
                .map(f -> new FruitDTO(
                        f.getId(),
                        f.getName(),
                        f.getWeightInKilos(),
                        f.getProvider().getId()
                ))
                .toList();
    }

    public FruitDTO getFruitById(Long id) {
        Fruit fruit = fruitRepository.findById(id)
                .orElseThrow(() -> new FruitNotFoundException(id));

        return new FruitDTO(
                fruit.getId(),
                fruit.getName(),
                fruit.getWeightInKilos(),
                fruit.getProvider().getId()
        );
    }

    public void deleteFruit(Long id) {

        Fruit fruit = fruitRepository.findById(id)
                .orElseThrow(() -> new FruitNotFoundException(id));

        fruitRepository.delete(fruit);
    }

    public FruitDTO updateFruit(Long id, FruitDTO fruitDTO) {

        Fruit fruit = fruitRepository.findById(id)
                .orElseThrow(() -> new FruitNotFoundException(id));

        Provider provider = providerRepository.findById(fruitDTO.getProviderId())
                .orElseThrow(() -> new ProviderNotFoundException("Provider not found"));

        fruit.setName(fruitDTO.getName());
        fruit.setWeightInKilos(fruitDTO.getWeightInKilos());
        fruit.setProvider(provider);

        Fruit saved = fruitRepository.save(fruit);

        FruitDTO response = new FruitDTO();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setWeightInKilos(saved.getWeightInKilos());
        response.setProviderId(provider.getId());

        return response;
    }
}
