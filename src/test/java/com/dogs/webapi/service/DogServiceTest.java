package com.dogs.webapi.service;

import com.dogs.webapi.dto.DogDto;
import com.dogs.webapi.entity.Dog;
import com.dogs.webapi.entity.Breed;
import com.dogs.webapi.exception.DuplicateResourceException;
import com.dogs.webapi.exception.ResourceNotFoundException;
import com.dogs.webapi.repository.DogRepository;
import com.dogs.webapi.repository.BreedRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DogServiceTest {

    @Mock
    private DogRepository dogRepository;

    @Mock
    private BreedRepository breedRepository;

    @InjectMocks
    private DogService dogService;

    private Breed testBreed;
    private Dog testDog;
    private DogDto testDogDto;

    @BeforeEach
    void setUp() {
        testBreed = new Breed("Labrador");
        testBreed.setId(1L);
        
        testDog = new Dog("Buddy", testBreed, null);
        testDog.setId(1L);
        
        testDogDto = new DogDto();
        testDogDto.setId(1L);
        testDogDto.setName("Buddy");
        testDogDto.setBreed("Labrador");
        testDogDto.setSubBreed(null);
    }

    @Test
    void whenGetAllDogs_thenReturnDogList() {
        when(dogRepository.findAllWithBreed()).thenReturn(Arrays.asList(testDog));
        
        List<DogDto> result = dogService.getAllDogs();
        
        assertEquals(1, result.size());
        assertEquals("Buddy", result.get(0).getName());
        assertEquals("Labrador", result.get(0).getBreed());
    }

    @Test
    void whenGetDogById_thenReturnDog() {
        when(dogRepository.findByIdWithBreed(1L)).thenReturn(Optional.of(testDog));
        
        DogDto result = dogService.getDogById(1L);
        
        assertEquals("Buddy", result.getName());
        verify(dogRepository).findByIdWithBreed(1L);
    }

    @Test
    void whenGetDogByIdNotFound_thenThrowException() {
        when(dogRepository.findByIdWithBreed(1L)).thenReturn(Optional.empty());
        
        assertThrows(ResourceNotFoundException.class, () -> dogService.getDogById(1L));
    }

    @Test
    void whenGetDogsByBreed_thenReturnDogs() {
        when(dogRepository.findByBreedName("Labrador")).thenReturn(Arrays.asList(testDog));
        
        List<DogDto> result = dogService.getDogsByBreed("Labrador");
        
        assertEquals(1, result.size());
        assertEquals("Buddy", result.get(0).getName());
    }

    @Test
    void whenGetDogsByBreedAndSubBreed_thenReturnDogs() {
        Dog dogWithSubBreed = new Dog("Charlie", testBreed, "Golden");
        when(dogRepository.findByBreedNameAndSubBreed("Labrador", "Golden"))
                .thenReturn(Arrays.asList(dogWithSubBreed));
        
        List<DogDto> result = dogService.getDogsByBreedAndSubBreed("Labrador", "Golden");
        
        assertEquals(1, result.size());
        assertEquals("Charlie", result.get(0).getName());
        assertEquals("Golden", result.get(0).getSubBreed());
    }

    @Test
    void whenSearchDogsByName_thenReturnDogs() {
        when(dogRepository.findByNameContainingIgnoreCase("buddy"))
                .thenReturn(Arrays.asList(testDog));
        
        List<DogDto> result = dogService.searchDogsByName("buddy");
        
        assertEquals(1, result.size());
        assertEquals("Buddy", result.get(0).getName());
    }

    @Test
    void whenCreateDog_thenReturnCreatedDog() {
        when(breedRepository.findByName("Labrador")).thenReturn(Optional.of(testBreed));
        when(dogRepository.existsByNameAndBreedName("Buddy", "Labrador")).thenReturn(false);
        when(dogRepository.save(any(Dog.class))).thenReturn(testDog);
        
        DogDto result = dogService.createDog(testDogDto);
        
        assertEquals("Buddy", result.getName());
        assertEquals("Labrador", result.getBreed());
        verify(dogRepository).save(any(Dog.class));
    }

    @Test
    void whenCreateDogWithNonExistentBreed_thenThrowException() {
        when(breedRepository.findByName("NonExistent")).thenReturn(Optional.empty());
        
        DogDto invalidDto = new DogDto();
        invalidDto.setName("Buddy");
        invalidDto.setBreed("NonExistent");
        
        assertThrows(ResourceNotFoundException.class, () -> dogService.createDog(invalidDto));
    }

    @Test
    void whenCreateDogWithDuplicateName_thenThrowException() {
        when(breedRepository.findByName("Labrador")).thenReturn(Optional.of(testBreed));
        when(dogRepository.existsByNameAndBreedName("Buddy", "Labrador")).thenReturn(true);
        
        assertThrows(DuplicateResourceException.class, () -> dogService.createDog(testDogDto));
    }

    @Test
    void whenUpdateDog_thenReturnUpdatedDog() {
        DogDto updateDto = new DogDto();
        updateDto.setName("Updated Buddy");
        updateDto.setBreed("Labrador");
        updateDto.setSubBreed("Golden");
        
        when(dogRepository.findById(1L)).thenReturn(Optional.of(testDog));
        when(breedRepository.findByName("Labrador")).thenReturn(Optional.of(testBreed));
        when(dogRepository.existsByNameAndBreedName("Updated Buddy", "Labrador")).thenReturn(false);
        when(dogRepository.save(any(Dog.class))).thenReturn(testDog);
        
        DogDto result = dogService.updateDog(1L, updateDto);
        
        verify(dogRepository).save(testDog);
    }

    @Test
    void whenUpdateDogNotFound_thenThrowException() {
        when(dogRepository.findById(1L)).thenReturn(Optional.empty());
        
        assertThrows(ResourceNotFoundException.class, () -> dogService.updateDog(1L, testDogDto));
    }

    @Test
    void whenDeleteDog_thenDeleteDog() {
        when(dogRepository.findById(1L)).thenReturn(Optional.of(testDog));
        
        dogService.deleteDog(1L);
        
        verify(dogRepository).delete(testDog);
    }

    @Test
    void whenDeleteDogNotFound_thenThrowException() {
        when(dogRepository.findById(1L)).thenReturn(Optional.empty());
        
        assertThrows(ResourceNotFoundException.class, () -> dogService.deleteDog(1L));
    }
}
