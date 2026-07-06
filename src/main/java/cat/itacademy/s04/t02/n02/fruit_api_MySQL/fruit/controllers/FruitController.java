package cat.itacademy.s04.t02.n02.fruit_api_MySQL.fruit.controllers;

import cat.itacademy.s04.t02.n02.fruit_api_MySQL.fruit.model.dto.FruitDTO;
import cat.itacademy.s04.t02.n02.fruit_api_MySQL.fruit.services.FruitService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fruits")
public class FruitController {

    private final FruitService fruitService;

    public FruitController(FruitService fruitService) {
        this.fruitService = fruitService;
    }

    @PostMapping
    public ResponseEntity<FruitDTO> createFruit(@Valid @RequestBody FruitDTO fruitDTO) {
        return new ResponseEntity<>(fruitService.createFruit(fruitDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<FruitDTO>> getFruitsByProviderId(@RequestParam Long providerId) {
        return ResponseEntity.ok(fruitService.getFruitsByProviderId(providerId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FruitDTO> getFruitById(@PathVariable Long id) {
        FruitDTO fruitDTO = fruitService.getFruitById(id);
        return ResponseEntity.ok(fruitDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFruit(@PathVariable Long id) {
        fruitService.deleteFruit(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<FruitDTO> updateFruit(
            @PathVariable Long id,
            @Valid @RequestBody FruitDTO fruitDTO) {

        FruitDTO fruitDTOUpdated = fruitService.updateFruit(id, fruitDTO);
        return ResponseEntity.ok(fruitDTOUpdated);
    }
}
