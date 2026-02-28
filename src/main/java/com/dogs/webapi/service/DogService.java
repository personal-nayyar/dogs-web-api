package com.dogs.webapi.service;

import com.dogs.webapi.dto.DogDto;
import com.dogs.webapi.entity.Dog;
import com.dogs.webapi.entity.Breed;
import com.dogs.webapi.exception.DuplicateResourceException;
import com.dogs.webapi.exception.ResourceNotFoundException;
import com.dogs.webapi.repository.DogRepository;
import com.dogs.webapi.repository.BreedRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class DogService {
    
    private final DogRepository dogRepository;
    private final BreedRepository breedRepository;
    
    public DogService(DogRepository dogRepository, BreedRepository breedRepository) {
        this.dogRepository = dogRepository;
        this.breedRepository = breedRepository;
    }
    
    @Transactional(readOnly = true)
    public List<DogDto> getAllDogs() {
        return dogRepository.findAllWithBreed().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public DogDto getDogById(Long id) {
        Dog dog = dogRepository.findByIdWithBreed(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dog", "id", id));
        return convertToDto(dog);
    }
    
    @Transactional(readOnly = true)
    public List<DogDto> getDogsByBreed(String breedName) {
        return dogRepository.findByBreedName(breedName).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<DogDto> getDogsByBreedAndSubBreed(String breedName, String subBreed) {
        return dogRepository.findByBreedNameAndSubBreed(breedName, subBreed).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<DogDto> searchDogsByName(String name) {
        return dogRepository.findByNameContainingIgnoreCase(name).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public DogDto createDog(DogDto dogDto) {
        Breed breed = breedRepository.findByName(dogDto.getBreed())
                .orElseThrow(() -> new ResourceNotFoundException("Breed", "name", dogDto.getBreed()));
        
        if (dogRepository.existsByNameAndBreedName(dogDto.getName(), dogDto.getBreed())) {
            throw new DuplicateResourceException("Dog", "name and breed", 
                    dogDto.getName() + " in " + dogDto.getBreed());
        }
        
        Dog dog = convertToEntity(dogDto, breed);
        Dog savedDog = dogRepository.save(dog);
        return convertToDto(savedDog);
    }
    
    public DogDto updateDog(Long id, DogDto dogDto) {
        Dog existingDog = dogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dog", "id", id));
        
        Breed breed = breedRepository.findByName(dogDto.getBreed())
                .orElseThrow(() -> new ResourceNotFoundException("Breed", "name", dogDto.getBreed()));
        
        if (!existingDog.getName().equals(dogDto.getName()) && 
            dogRepository.existsByNameAndBreedName(dogDto.getName(), dogDto.getBreed())) {
            throw new DuplicateResourceException("Dog", "name and breed", 
                    dogDto.getName() + " in " + dogDto.getBreed());
        }
        
        existingDog.setName(dogDto.getName());
        existingDog.setBreed(breed);
        existingDog.setSubBreed(dogDto.getSubBreed());
        
        Dog updatedDog = dogRepository.save(existingDog);
        return convertToDto(updatedDog);
    }
    
    public void deleteDog(Long id) {
        Dog dog = dogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dog", "id", id));
        dogRepository.delete(dog);
    }
    
    private DogDto convertToDto(Dog dog) {
        DogDto dto = new DogDto();
        dto.setId(dog.getId());
        dto.setName(dog.getName());
        dto.setBreed(dog.getBreed().getName());
        dto.setSubBreed(dog.getSubBreed());
        return dto;
    }
    
    private Dog convertToEntity(DogDto dto, Breed breed) {
        Dog dog = new Dog();
        dog.setName(dto.getName());
        dog.setBreed(breed);
        dog.setSubBreed(dto.getSubBreed());
        return dog;
    }
}
