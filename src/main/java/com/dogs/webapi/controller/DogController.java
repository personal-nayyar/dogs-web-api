package com.dogs.webapi.controller;

import com.dogs.webapi.dto.DogDto;
import com.dogs.webapi.service.DogService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dogs")
@CrossOrigin(origins = "*")
public class DogController {
    
    private final DogService dogService;
    
    public DogController(DogService dogService) {
        this.dogService = dogService;
    }
    
    @GetMapping
    public ResponseEntity<List<DogDto>> getAllDogs() {
        List<DogDto> dogs = dogService.getAllDogs();
        return ResponseEntity.ok(dogs);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<DogDto> getDogById(@PathVariable Long id) {
        DogDto dog = dogService.getDogById(id);
        return ResponseEntity.ok(dog);
    }
    
    @GetMapping("/breed/{breedName}")
    public ResponseEntity<List<DogDto>> getDogsByBreed(@PathVariable String breedName) {
        List<DogDto> dogs = dogService.getDogsByBreed(breedName);
        return ResponseEntity.ok(dogs);
    }
    
    @GetMapping("/breed/{breedName}/subbreed/{subBreed}")
    public ResponseEntity<List<DogDto>> getDogsByBreedAndSubBreed(
            @PathVariable String breedName, 
            @PathVariable String subBreed) {
        List<DogDto> dogs = dogService.getDogsByBreedAndSubBreed(breedName, subBreed);
        return ResponseEntity.ok(dogs);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<DogDto>> searchDogsByName(@RequestParam String name) {
        List<DogDto> dogs = dogService.searchDogsByName(name);
        return ResponseEntity.ok(dogs);
    }
    
    @PostMapping
    public ResponseEntity<DogDto> createDog(@Valid @RequestBody DogDto dogDto) {
        DogDto createdDog = dogService.createDog(dogDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDog);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<DogDto> updateDog(@PathVariable Long id, @Valid @RequestBody DogDto dogDto) {
        DogDto updatedDog = dogService.updateDog(id, dogDto);
        return ResponseEntity.ok(updatedDog);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDog(@PathVariable Long id) {
        dogService.deleteDog(id);
        return ResponseEntity.noContent().build();
    }
}
