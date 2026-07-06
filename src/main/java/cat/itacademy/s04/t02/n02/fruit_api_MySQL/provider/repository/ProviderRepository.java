package cat.itacademy.s04.t02.n02.fruit_api_MySQL.provider.repository;

import cat.itacademy.s04.t02.n02.fruit_api_MySQL.provider.model.Provider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProviderRepository extends JpaRepository<Provider, Long> {
    boolean existsByName(String name);
    List<Provider> findAllByOrderByIdAsc();
}
