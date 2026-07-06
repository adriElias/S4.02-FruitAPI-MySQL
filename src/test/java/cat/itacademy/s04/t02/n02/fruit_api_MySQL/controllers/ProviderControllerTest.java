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
public class ProviderControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ProviderRepository providerRepository;

    @Autowired
    private FruitRepository fruitRepository;

    @BeforeEach
    void setUp() {
        fruitRepository.deleteAll();
        providerRepository.deleteAll();
    }

    @Test
    void createProvider_Returns201_WhenDataIsValid() throws Exception {

        ProviderDTO providerDTO = new ProviderDTO();
        providerDTO.setName("FreshFruits");
        providerDTO.setCountry("Spain");

        mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(providerDTO)))
                .andExpect(status().isCreated());
    }

    @Test
    void createProvider_Returns400_WhenNameIsBlank() throws Exception {

        ProviderDTO providerDTO = new ProviderDTO();
        providerDTO.setName("");
        providerDTO.setCountry("Spain");

        mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(providerDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createProvider_Returns400_WhenNameAlreadyExists() throws Exception {

        ProviderDTO providerDTO1 = new ProviderDTO();
        providerDTO1.setName("FreshFruits");
        providerDTO1.setCountry("Spain");

        mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(providerDTO1)))
                .andExpect(status().isCreated());

        ProviderDTO providerDTO2 = new ProviderDTO();
        providerDTO2.setName("FreshFruits");
        providerDTO2.setCountry("France");

        mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(providerDTO2)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateProvider_Returns200_WhenDataIsValid() throws Exception {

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

        ProviderDTO updated = new ProviderDTO();
        updated.setName("FruitesCorp Updated");
        updated.setCountry("France");

        mockMvc.perform(put("/providers/" + savedProvider.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("FruitesCorp Updated"))
                .andExpect(jsonPath("$.country").value("France"));
    }

    @Test
    void updateProvider_Returns404_WhenProviderDoesNotExist() throws Exception {

        ProviderDTO updated = new ProviderDTO();
        updated.setName("NewFruites");
        updated.setCountry("Spain");

        mockMvc.perform(put("/providers/666")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateProvider_Returns400_WhenNameIsEmpty() throws Exception {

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

        ProviderDTO updated = new ProviderDTO();
        updated.setName("");
        updated.setCountry("France");

        mockMvc.perform(put("/providers/" + savedProvider.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateProvider_Returns400_WhenNameAlreadyExists() throws Exception {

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

        ProviderDTO provider2 = new ProviderDTO();
        provider2.setName("Fruites");
        provider2.setCountry("France");

        String provider2Response = mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(provider2)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        ProviderDTO saved2 = objectMapper.readValue(provider2Response, ProviderDTO.class);

        ProviderDTO updated = new ProviderDTO();
        updated.setName("FruitesCorp");
        updated.setCountry("Germany");

        mockMvc.perform(put("/providers/" + saved2.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deleteProvider_Returns200_WhenProviderExists() throws Exception {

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

        mockMvc.perform(delete("/providers/" + savedProvider.getId()))
                .andExpect(status().isOk());
    }

    @Test
    void deleteProvider_Returns404_WhenProviderDoesNotExist() throws Exception {

        mockMvc.perform(delete("/providers/666"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteProvider_Returns400_WhenProviderHasFruits() throws Exception {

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

        mockMvc.perform(post("/fruits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fruitDTO)))
                .andExpect(status().isCreated());

        mockMvc.perform(delete("/providers/" + savedProvider.getId()))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getAllProviders_ReturnsListOfProviders() throws Exception {

        ProviderDTO provider1 = new ProviderDTO();
        provider1.setName("FruitesCorp");
        provider1.setCountry("Spain");

        mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(provider1)))
                .andExpect(status().isCreated());

        ProviderDTO provider2 = new ProviderDTO();
        provider2.setName("FreshFruits");
        provider2.setCountry("France");

        mockMvc.perform(post("/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(provider2)))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/providers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("FruitesCorp"))
                .andExpect(jsonPath("$[0].country").value("Spain"))
                .andExpect(jsonPath("$[1].name").value("FreshFruits"))
                .andExpect(jsonPath("$[1].country").value("France"));
    }

    @Test
    void getProviderById_ReturnsProvider() throws Exception {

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

        mockMvc.perform(get("/providers/" + savedProvider.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("FruitesCorp"))
                .andExpect(jsonPath("$.country").value("Spain"));
    }

    @Test
    void getProviderById_Returns404_WhenNotFound() throws Exception {

        mockMvc.perform(get("/providers/666"))
                .andExpect(status().isNotFound());
    }
}
