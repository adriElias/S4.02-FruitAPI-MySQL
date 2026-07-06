package cat.itacademy.s04.t02.n02.fruit_api_MySQL.controllers;

import cat.itacademy.s04.t02.n02.fruit_api_MySQL.fruit.model.dto.FruitDTO;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.fruit.repository.FruitRepository;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.provider.model.dto.ProviderDTO;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.provider.repository.ProviderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)

public class FruitControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private FruitRepository fruitRepository;

    @Autowired
    private ProviderRepository providerRepository;

    @BeforeEach
    void setUp() {
        fruitRepository.deleteAll();
        providerRepository.deleteAll();
    }

    @Test
    void createFruit_Returns201_WhenDataIsValid() throws Exception {

        ProviderDTO provider = new ProviderDTO();
        provider.setName("FreshFruits");
        provider.setCountry("Spain");

        String providerResponse = mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(provider)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        ProviderDTO savedProvider = objectMapper.readValue(providerResponse, ProviderDTO.class);

        FruitDTO fruit = new FruitDTO();
        fruit.setName("Apple");
        fruit.setWeightInKilos(10);
        fruit.setProviderId(savedProvider.getId());

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruit)))
                .andExpect(status().isCreated());
    }

    @Test
    void createFruit_Returns400_WhenNameIsBlank() throws Exception {

        ProviderDTO providerDTO = new ProviderDTO();
        providerDTO.setName("FruitesCorp");
        providerDTO.setCountry("Spain");

        String providerResponse = mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(providerDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        ProviderDTO savedProvider = objectMapper.readValue(providerResponse, ProviderDTO.class);

        FruitDTO fruitDTO = new FruitDTO();
        fruitDTO.setName("");
        fruitDTO.setWeightInKilos(10);
        fruitDTO.setProviderId(savedProvider.getId());

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createFruit_Returns400_WhenWeightIsInvalid() throws Exception {

        ProviderDTO providerDTO = new ProviderDTO();
        providerDTO.setName("FruitesCorp");
        providerDTO.setCountry("Spain");

        String providerResponse = mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(providerDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        ProviderDTO savedProvider = objectMapper.readValue(providerResponse, ProviderDTO.class);

        FruitDTO fruitDTO = new FruitDTO();
        fruitDTO.setName("Apple");
        fruitDTO.setWeightInKilos(0);
        fruitDTO.setProviderId(savedProvider.getId());

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createFruit_Returns400_WhenProviderIdIsNull() throws Exception {

        FruitDTO fruitDTO = new FruitDTO();
        fruitDTO.setName("Apple");
        fruitDTO.setWeightInKilos(10);
        fruitDTO.setProviderId(null);

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createFruit_Returns404_WhenProviderDoesNotExist() throws Exception {

        FruitDTO fruitDTO = new FruitDTO();
        fruitDTO.setName("Banana");
        fruitDTO.setWeightInKilos(5);
        fruitDTO.setProviderId(999L);

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTO)))
                .andExpect(status().isNotFound());
    }

    @Test
    void getFruitsByProviderId_Returns200_WhenProviderExists() throws Exception {

        ProviderDTO providerDTO = new ProviderDTO();
        providerDTO.setName("Fruites");
        providerDTO.setCountry("Spain");

        String providerResponse = mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(providerDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        ProviderDTO savedProvider = objectMapper.readValue(providerResponse, ProviderDTO.class);

        FruitDTO fruit1 = new FruitDTO();
        fruit1.setName("Apple");
        fruit1.setWeightInKilos(10);
        fruit1.setProviderId(savedProvider.getId());

        FruitDTO fruit2 = new FruitDTO();
        fruit2.setName("Banana");
        fruit2.setWeightInKilos(5);
        fruit2.setProviderId(savedProvider.getId());

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruit1)))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruit2)))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/fruits")
                        .param("providerId", savedProvider.getId().toString())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void getFruitsByProviderId_Returns404_WhenProviderDoesNotExist() throws Exception {

        mockMvc.perform(get("/fruits")
                        .param("providerId", "999")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteFruit_Returns200_WhenFruitExists() throws Exception {

        ProviderDTO providerDTO = new ProviderDTO();
        providerDTO.setName("FruitesCorp");
        providerDTO.setCountry("Spain");

        String providerResponse = mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(providerDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        ProviderDTO savedProvider = objectMapper.readValue(providerResponse, ProviderDTO.class);

        FruitDTO fruit = new FruitDTO();
        fruit.setName("Apple");
        fruit.setWeightInKilos(10);
        fruit.setProviderId(savedProvider.getId());

        String fruitResponse = mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruit)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        FruitDTO savedFruit = objectMapper.readValue(fruitResponse, FruitDTO.class);

        mockMvc.perform(delete("/fruits/" + savedFruit.getId()))
                .andExpect(status().isOk());
    }

    @Test
    void deleteFruit_Returns404_WhenFruitDoesNotExist() throws Exception {

        mockMvc.perform(delete("/fruits/999")) // ID inexistente
                .andExpect(status().isNotFound());
    }

    @Test
    void updateFruit_Returns200_WhenDataIsValid() throws Exception {

        ProviderDTO provider1 = new ProviderDTO();
        provider1.setName("FruitesCorp");
        provider1.setCountry("Spain");

        String provider1Response = mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(provider1)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        ProviderDTO saved1 = objectMapper.readValue(provider1Response, ProviderDTO.class);

        FruitDTO fruitDTO = new FruitDTO();
        fruitDTO.setName("Apple");
        fruitDTO.setWeightInKilos(5);
        fruitDTO.setProviderId(saved1.getId());

        String fruitResponse = mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        FruitDTO savedFruit = objectMapper.readValue(fruitResponse, FruitDTO.class);

        ProviderDTO provider2 = new ProviderDTO();
        provider2.setName("FreshFruits");
        provider2.setCountry("France");

        String provider2Response = mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(provider2)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        ProviderDTO saved2 = objectMapper.readValue(provider2Response, ProviderDTO.class);

        FruitDTO updated = new FruitDTO();
        updated.setName("Green Apple");
        updated.setWeightInKilos(7);
        updated.setProviderId(saved2.getId());

        mockMvc.perform(put("/fruits/" + savedFruit.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Green Apple"))
                .andExpect(jsonPath("$.weightInKilos").value(7))
                .andExpect(jsonPath("$.providerId").value(saved2.getId()));
    }

    @Test
    void updateFruit_Returns404_WhenFruitDoesNotExist() throws Exception {

        FruitDTO updated = new FruitDTO();
        updated.setName("UpdatedFruit");
        updated.setWeightInKilos(9);
        updated.setProviderId(1L);

        mockMvc.perform(put("/fruits/666")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateFruit_Returns404_WhenProviderDoesNotExist() throws Exception {

        ProviderDTO providerDTO = new ProviderDTO();
        providerDTO.setName("FruitesCorp");
        providerDTO.setCountry("Spain");

        String providerResponse = mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(providerDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        ProviderDTO savedProvider = objectMapper.readValue(providerResponse, ProviderDTO.class);

        FruitDTO fruitDTO = new FruitDTO();
        fruitDTO.setName("Apple");
        fruitDTO.setWeightInKilos(30);
        fruitDTO.setProviderId(savedProvider.getId());

        String fruitResponse = mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        FruitDTO savedFruit = objectMapper.readValue(fruitResponse, FruitDTO.class);

        FruitDTO updated = new FruitDTO();
        updated.setName("UpdatedApple");
        updated.setWeightInKilos(40);
        updated.setProviderId(666L);

        mockMvc.perform(put("/fruits/" + savedFruit.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateFruit_Returns400_WhenNameIsEmpty() throws Exception {

        ProviderDTO providerDTO = new ProviderDTO();
        providerDTO.setName("FruitesCorp");
        providerDTO.setCountry("Spain");

        String providerResponse = mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(providerDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        ProviderDTO savedProvider = objectMapper.readValue(providerResponse, ProviderDTO.class);

        FruitDTO fruitDTO = new FruitDTO();
        fruitDTO.setName("Apple");
        fruitDTO.setWeightInKilos(10);
        fruitDTO.setProviderId(savedProvider.getId());

        String fruitResponse = mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        FruitDTO savedFruit = objectMapper.readValue(fruitResponse, FruitDTO.class);

        FruitDTO updated = new FruitDTO();
        updated.setName("");
        updated.setWeightInKilos(20);
        updated.setProviderId(savedProvider.getId());

        mockMvc.perform(put("/fruits/" + savedFruit.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateFruit_Returns400_WhenWeightIsInvalid() throws Exception {

        ProviderDTO providerDTO = new ProviderDTO();
        providerDTO.setName("FruitesCorp");
        providerDTO.setCountry("Spain");

        String providerResponse = mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(providerDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        ProviderDTO savedProvider = objectMapper.readValue(providerResponse, ProviderDTO.class);

        FruitDTO fruitDTO = new FruitDTO();
        fruitDTO.setName("Apple");
        fruitDTO.setWeightInKilos(10);
        fruitDTO.setProviderId(savedProvider.getId());

        String fruitResponse = mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        FruitDTO savedFruit = objectMapper.readValue(fruitResponse, FruitDTO.class);

        FruitDTO updated = new FruitDTO();
        updated.setName("UpdatedApple");
        updated.setWeightInKilos(0);
        updated.setProviderId(savedProvider.getId());

        mockMvc.perform(put("/fruits/" + savedFruit.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateFruit_Returns400_WhenProviderIdIsNull() throws Exception {

        ProviderDTO providerDTO = new ProviderDTO();
        providerDTO.setName("FruitesCorp");
        providerDTO.setCountry("Spain");

        String providerResponse = mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(providerDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        ProviderDTO savedProvider = objectMapper.readValue(providerResponse, ProviderDTO.class);

        FruitDTO fruitDTO = new FruitDTO();
        fruitDTO.setName("Apple");
        fruitDTO.setWeightInKilos(10);
        fruitDTO.setProviderId(savedProvider.getId());

        String fruitResponse = mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        FruitDTO savedFruit = objectMapper.readValue(fruitResponse, FruitDTO.class);

        FruitDTO updated = new FruitDTO();
        updated.setName("UpdatedApple");
        updated.setWeightInKilos(20);
        updated.setProviderId(null);

        mockMvc.perform(put("/fruits/" + savedFruit.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isBadRequest());
    }
}
