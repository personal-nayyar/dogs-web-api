package com.dogs.webapi.controller;

import com.dogs.webapi.dto.BreedDto;
import com.dogs.webapi.service.BreedService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/breeds")
@CrossOrigin(origins = "*")
public class BreedController {
    
    private final BreedService breedService;
    
    public BreedController(BreedService breedService) {
        this.breedService = breedService;
    }
    
    @GetMapping
    public ResponseEntity<List<BreedDto>> getAllBreeds() {
        List<BreedDto> breeds = breedService.getAllBreeds();
        return ResponseEntity.ok(breeds);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<BreedDto> getBreedById(@PathVariable Long id) {
        BreedDto breed = breedService.getBreedById(id);
        return ResponseEntity.ok(breed);
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<BreedDto> getBreedByName(@PathVariable String name) {
        BreedDto breed = breedService.getBreedByName(name);
        return ResponseEntity.ok(breed);
    }
    
    @PostMapping
    public ResponseEntity<BreedDto> createBreed(@Valid @RequestBody BreedDto breedDto) {
        BreedDto createdBreed = breedService.createBreed(breedDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBreed);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<BreedDto> updateBreed(@PathVariable Long id, @Valid @RequestBody BreedDto breedDto) {
        BreedDto updatedBreed = breedService.updateBreed(id, breedDto);
        return ResponseEntity.ok(updatedBreed);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBreed(@PathVariable Long id) {
        breedService.deleteBreed(id);
        return ResponseEntity.noContent().build();
    }
}
