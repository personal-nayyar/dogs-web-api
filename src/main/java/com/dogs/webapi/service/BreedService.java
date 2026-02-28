package com.dogs.webapi.service;

import com.dogs.webapi.dto.BreedDto;
import com.dogs.webapi.entity.Breed;
import com.dogs.webapi.exception.DuplicateResourceException;
import com.dogs.webapi.exception.ResourceNotFoundException;
import com.dogs.webapi.repository.BreedRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BreedService {
    
    private final BreedRepository breedRepository;
    
    public BreedService(BreedRepository breedRepository) {
        this.breedRepository = breedRepository;
    }
    
    @Transactional(readOnly = true)
    public List<BreedDto> getAllBreeds() {
        return breedRepository.findAllWithDogs().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public BreedDto getBreedById(Long id) {
        Breed breed = breedRepository.findByIdWithDogs(id)
                .orElseThrow(() -> new ResourceNotFoundException("Breed", "id", id));
        return convertToDto(breed);
    }
    
    @Transactional(readOnly = true)
    public BreedDto getBreedByName(String name) {
        Breed breed = breedRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Breed", "name", name));
        return convertToDto(breed);
    }
    
    public BreedDto createBreed(BreedDto breedDto) {
        if (breedRepository.existsByName(breedDto.getName())) {
            throw new DuplicateResourceException("Breed", "name", breedDto.getName());
        }
        
        Breed breed = convertToEntity(breedDto);
        Breed savedBreed = breedRepository.save(breed);
        return convertToDto(savedBreed);
    }
    
    public BreedDto updateBreed(Long id, BreedDto breedDto) {
        Breed existingBreed = breedRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Breed", "id", id));
        
        if (!existingBreed.getName().equals(breedDto.getName()) && 
            breedRepository.existsByName(breedDto.getName())) {
            throw new DuplicateResourceException("Breed", "name", breedDto.getName());
        }
        
        existingBreed.setName(breedDto.getName());
        Breed updatedBreed = breedRepository.save(existingBreed);
        return convertToDto(updatedBreed);
    }
    
    public void deleteBreed(Long id) {
        Breed breed = breedRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Breed", "id", id));
        
        if (!breed.getDogs().isEmpty()) {
            throw new IllegalStateException("Cannot delete breed with associated dogs. " +
                    "Please reassign or delete the dogs first.");
        }
        
        breedRepository.delete(breed);
    }
    
    private BreedDto convertToDto(Breed breed) {
        BreedDto dto = new BreedDto();
        dto.setId(breed.getId());
        dto.setName(breed.getName());
        dto.setSubBreeds(breed.getDogs().stream()
                .map(dog -> dog.getSubBreed())
                .filter(subBreed -> subBreed != null && !subBreed.isEmpty())
                .distinct()
                .sorted()
                .collect(Collectors.toList()));
        return dto;
    }
    
    private Breed convertToEntity(BreedDto dto) {
        Breed breed = new Breed();
        breed.setName(dto.getName());
        return breed;
    }
}
