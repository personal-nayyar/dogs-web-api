package com.dogs.webapi.service;

import com.dogs.webapi.dto.BreedDto;
import com.dogs.webapi.entity.Breed;
import com.dogs.webapi.entity.Dog;
import com.dogs.webapi.exception.DuplicateResourceException;
import com.dogs.webapi.exception.ResourceNotFoundException;
import com.dogs.webapi.repository.BreedRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BreedServiceTest {

    @Mock
    private BreedRepository breedRepository;

    @InjectMocks
    private BreedService breedService;

    private Breed testBreed;
    private BreedDto testBreedDto;

    @BeforeEach
    void setUp() {
        testBreed = new Breed("Labrador");
        testBreed.setId(1L);
        
        testBreedDto = new BreedDto();
        testBreedDto.setId(1L);
        testBreedDto.setName("Labrador");
    }

    @Test
    void whenGetAllBreeds_thenReturnBreedList() {
        Dog dog1 = new Dog("Buddy", testBreed, null);
        Dog dog2 = new Dog("Max", testBreed, "Golden");
        testBreed.setDogs(new HashSet<>(Arrays.asList(dog1, dog2)));
        
        when(breedRepository.findAllWithDogs()).thenReturn(Arrays.asList(testBreed));
        
        List<BreedDto> result = breedService.getAllBreeds();
        
        assertEquals(1, result.size());
        assertEquals("Labrador", result.get(0).getName());
        assertEquals(Arrays.asList("Golden"), result.get(0).getSubBreeds());
    }

    @Test
    void whenGetBreedById_thenReturnBreed() {
        when(breedRepository.findByIdWithDogs(1L)).thenReturn(Optional.of(testBreed));
        
        BreedDto result = breedService.getBreedById(1L);
        
        assertEquals("Labrador", result.getName());
        verify(breedRepository).findByIdWithDogs(1L);
    }

    @Test
    void whenGetBreedByIdNotFound_thenThrowException() {
        when(breedRepository.findByIdWithDogs(1L)).thenReturn(Optional.empty());
        
        assertThrows(ResourceNotFoundException.class, () -> breedService.getBreedById(1L));
    }

    @Test
    void whenGetBreedByName_thenReturnBreed() {
        when(breedRepository.findByName("Labrador")).thenReturn(Optional.of(testBreed));
        
        BreedDto result = breedService.getBreedByName("Labrador");
        
        assertEquals("Labrador", result.getName());
        verify(breedRepository).findByName("Labrador");
    }

    @Test
    void whenCreateBreed_thenReturnCreatedBreed() {
        BreedDto newBreedDto = new BreedDto();
        newBreedDto.setName("Poodle");
        
        when(breedRepository.existsByName("Poodle")).thenReturn(false);
        when(breedRepository.save(any(Breed.class))).thenReturn(new Breed("Poodle"));
        
        BreedDto result = breedService.createBreed(newBreedDto);
        
        assertEquals("Poodle", result.getName());
        verify(breedRepository).save(any(Breed.class));
    }

    @Test
    void whenCreateBreedWithDuplicateName_thenThrowException() {
        when(breedRepository.existsByName("Labrador")).thenReturn(true);
        
        BreedDto duplicateDto = new BreedDto();
        duplicateDto.setName("Labrador");
        
        assertThrows(DuplicateResourceException.class, () -> breedService.createBreed(duplicateDto));
    }

    @Test
    void whenUpdateBreed_thenReturnUpdatedBreed() {
        BreedDto updateDto = new BreedDto();
        updateDto.setName("Updated Lab");
        
        when(breedRepository.findById(1L)).thenReturn(Optional.of(testBreed));
        when(breedRepository.existsByName("Updated Lab")).thenReturn(false);
        when(breedRepository.save(any(Breed.class))).thenReturn(testBreed);
        
        BreedDto result = breedService.updateBreed(1L, updateDto);
        
        verify(breedRepository).save(testBreed);
    }

    @Test
    void whenUpdateBreedWithDuplicateName_thenThrowException() {
        BreedDto updateDto = new BreedDto();
        updateDto.setName("Poodle");
        
        when(breedRepository.findById(1L)).thenReturn(Optional.of(testBreed));
        when(breedRepository.existsByName("Poodle")).thenReturn(true);
        
        assertThrows(DuplicateResourceException.class, () -> breedService.updateBreed(1L, updateDto));
    }

    @Test
    void whenDeleteBreed_thenDeleteBreed() {
        when(breedRepository.findById(1L)).thenReturn(Optional.of(testBreed));
        
        breedService.deleteBreed(1L);
        
        verify(breedRepository).delete(testBreed);
    }

    @Test
    void whenDeleteBreedWithDogs_thenThrowException() {
        Dog dog = new Dog("Buddy", testBreed, null);
        testBreed.setDogs(new HashSet<>(Arrays.asList(dog)));
        
        when(breedRepository.findById(1L)).thenReturn(Optional.of(testBreed));
        
        assertThrows(IllegalStateException.class, () -> breedService.deleteBreed(1L));
    }
}
