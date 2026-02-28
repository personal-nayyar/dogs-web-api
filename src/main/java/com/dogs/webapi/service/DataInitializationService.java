package com.dogs.webapi.service;

import com.dogs.webapi.entity.Breed;
import com.dogs.webapi.entity.Dog;
import com.dogs.webapi.repository.BreedRepository;
import com.dogs.webapi.repository.DogRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Component
public class DataInitializationService implements CommandLineRunner {
    
    private final BreedRepository breedRepository;
    private final DogRepository dogRepository;
    private final ObjectMapper objectMapper;
    
    public DataInitializationService(BreedRepository breedRepository, 
                                   DogRepository dogRepository,
                                   ObjectMapper objectMapper) {
        this.breedRepository = breedRepository;
        this.dogRepository = dogRepository;
        this.objectMapper = objectMapper;
    }
    
    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (breedRepository.count() == 0) {
            initializeData();
        }
    }
    
    private void initializeData() throws IOException {
        ClassPathResource resource = new ClassPathResource("dog.json");
        Map<String, List<String>> dogData = objectMapper.readValue(
                resource.getFile(), 
                Map.class
        );
        
        for (Map.Entry<String, List<String>> entry : dogData.entrySet()) {
            String breedName = entry.getKey();
            List<String> subBreeds = entry.getValue();
            
            Breed breed = new Breed(breedName);
            breedRepository.save(breed);
            
            if (subBreeds != null && !subBreeds.isEmpty()) {
                for (String subBreedName : subBreeds) {
                    Dog dog = new Dog(
                        breedName + " " + subBreedName,
                        breed,
                        subBreedName
                    );
                    dogRepository.save(dog);
                }
            } else {
                Dog dog = new Dog(breedName + " Sample", breed, null);
                dogRepository.save(dog);
            }
        }
        
        System.out.println("Successfully initialized " + breedRepository.count() + 
                         " breeds and " + dogRepository.count() + " dogs.");
    }
}
