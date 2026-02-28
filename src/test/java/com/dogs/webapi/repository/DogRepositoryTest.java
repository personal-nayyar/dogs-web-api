package com.dogs.webapi.repository;

import com.dogs.webapi.entity.Breed;
import com.dogs.webapi.entity.Dog;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class DogRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private DogRepository dogRepository;

    private Breed testBreed;
    private Dog testDog;

    @BeforeEach
    void setUp() {
        testBreed = new Breed("Labrador");
        entityManager.persistAndFlush(testBreed);
        
        testDog = new Dog("Buddy", testBreed, null);
        entityManager.persistAndFlush(testDog);
    }

    @Test
    void whenFindByBreedName_thenReturnDogs() {
        List<Dog> dogs = dogRepository.findByBreedName("Labrador");
        
        assertEquals(1, dogs.size());
        assertEquals("Buddy", dogs.get(0).getName());
    }

    @Test
    void whenFindByBreedNameAndSubBreed_thenReturnDogs() {
        Dog dogWithSubBreed = new Dog("Charlie", testBreed, "Golden");
        entityManager.persistAndFlush(dogWithSubBreed);
        
        List<Dog> dogs = dogRepository.findByBreedNameAndSubBreed("Labrador", "Golden");
        
        assertEquals(1, dogs.size());
        assertEquals("Charlie", dogs.get(0).getName());
    }

    @Test
    void whenFindByNameContainingIgnoreCase_thenReturnDogs() {
        Dog dog2 = new Dog("Buddy Jr", testBreed, null);
        entityManager.persistAndFlush(dog2);
        
        List<Dog> dogs = dogRepository.findByNameContainingIgnoreCase("buddy");
        
        assertEquals(2, dogs.size());
        assertTrue(dogs.stream().anyMatch(d -> d.getName().equals("Buddy")));
        assertTrue(dogs.stream().anyMatch(d -> d.getName().equals("Buddy Jr")));
    }

    @Test
    void whenFindByIdWithBreed_thenReturnDogWithBreed() {
        Optional<Dog> found = dogRepository.findByIdWithBreed(testDog.getId());
        
        assertTrue(found.isPresent());
        assertEquals("Buddy", found.get().getName());
        assertEquals("Labrador", found.get().getBreed().getName());
    }

    @Test
    void whenFindAllWithBreed_thenReturnDogsWithBreed() {
        Breed anotherBreed = new Breed("Poodle");
        Dog dog2 = new Dog("Max", anotherBreed, null);
        
        entityManager.persistAndFlush(anotherBreed);
        entityManager.persistAndFlush(dog2);
        
        List<Dog> dogs = dogRepository.findAllWithBreed();
        
        assertEquals(2, dogs.size());
        assertTrue(dogs.stream().anyMatch(d -> d.getName().equals("Buddy")));
        assertTrue(dogs.stream().anyMatch(d -> d.getName().equals("Max")));
    }

    @Test
    void whenExistsByNameAndBreedName_thenReturnTrue() {
        boolean exists = dogRepository.existsByNameAndBreedName("Buddy", "Labrador");
        
        assertTrue(exists);
    }

    @Test
    void whenExistsByNameAndBreedNameNotFound_thenReturnFalse() {
        boolean exists = dogRepository.existsByNameAndBreedName("Max", "Labrador");
        
        assertFalse(exists);
    }

    @Test
    void whenCountByBreedName_thenReturnCount() {
        Dog dog2 = new Dog("Max", testBreed, null);
        entityManager.persistAndFlush(dog2);
        
        long count = dogRepository.countByBreedName("Labrador");
        
        assertEquals(2, count);
    }
}
