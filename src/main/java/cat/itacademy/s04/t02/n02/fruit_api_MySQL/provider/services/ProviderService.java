package cat.itacademy.s04.t02.n02.fruit_api_MySQL.provider.services;

import cat.itacademy.s04.t02.n02.fruit_api_MySQL.exception.ProviderAlreadyExistsException;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.exception.ProviderHasFruitsException;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.exception.ProviderNotFoundException;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.fruit.repository.FruitRepository;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.provider.model.Provider;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.provider.model.dto.ProviderDTO;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.provider.repository.ProviderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProviderService {

    private final ProviderRepository providerRepository;
    private final FruitRepository fruitRepository;

    public ProviderService(ProviderRepository providerRepository, FruitRepository fruitRepository) {
        this.providerRepository = providerRepository;
        this.fruitRepository = fruitRepository;
    }

    public ProviderDTO createProvider(ProviderDTO providerDTO) {

        if (providerRepository.existsByName(providerDTO.getName())) {
            throw new ProviderAlreadyExistsException("Provider name already exists");
        }

        Provider provider = new Provider();
        provider.setName(providerDTO.getName());
        provider.setCountry(providerDTO.getCountry());

        Provider saved = providerRepository.save(provider);

        ProviderDTO response = new ProviderDTO();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setCountry(saved.getCountry());

        return response;
    }

    public List<ProviderDTO> getAllProviders() {
        return providerRepository.findAllByOrderByIdAsc()
                .stream()
                .map(p -> {
                    ProviderDTO providerDTO = new ProviderDTO();
                    providerDTO.setId(p.getId());
                    providerDTO.setName(p.getName());
                    providerDTO.setCountry(p.getCountry());
                    return providerDTO;
                })
                .toList();
    }

    public ProviderDTO getProviderById(Long id) {
        Provider provider = providerRepository.findById(id)
                .orElseThrow(() -> new ProviderNotFoundException("Provider not found"));

        ProviderDTO response = new ProviderDTO();
        response.setId(provider.getId());
        response.setName(provider.getName());
        response.setCountry(provider.getCountry());
        return response;
    }

    public ProviderDTO updateProvider(Long id, ProviderDTO providerDTO) {

        Provider provider = providerRepository.findById(id)
                .orElseThrow(() -> new ProviderNotFoundException("Provider not found"));

        if (providerRepository.existsByName(providerDTO.getName()) && !provider.getName().equals(providerDTO.getName())) {
            throw new ProviderAlreadyExistsException("Provider name already exists");
        }

        provider.setName(providerDTO.getName());
        provider.setCountry(providerDTO.getCountry());

        Provider saved = providerRepository.save(provider);

        ProviderDTO response = new ProviderDTO();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setCountry(saved.getCountry());

        return response;
    }

    public void deleteProvider(Long id) {

        Provider provider = providerRepository.findById(id)
                .orElseThrow(() -> new ProviderNotFoundException("Provider not found"));

        if (fruitRepository.existsByProviderId(id)) {
            throw new ProviderHasFruitsException("Provider cannot be deleted because it has fruits");
        }
        providerRepository.delete(provider);
    }
}
