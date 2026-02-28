package com.dogs.webapi.repository;

import com.dogs.webapi.entity.Breed;
import com.dogs.webapi.entity.Dog;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class BreedRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private BreedRepository breedRepository;

    private Breed testBreed;

    @BeforeEach
    void setUp() {
        testBreed = new Breed("Labrador");
        entityManager.persistAndFlush(testBreed);
    }

    @Test
    void whenFindByName_thenReturnBreed() {
        Optional<Breed> found = breedRepository.findByName("Labrador");
        
        assertTrue(found.isPresent());
        assertEquals("Labrador", found.get().getName());
    }

    @Test
    void whenFindByNameNotFound_thenReturnEmpty() {
        Optional<Breed> found = breedRepository.findByName("NonExistent");
        
        assertFalse(found.isPresent());
    }

    @Test
    void whenExistsByName_thenReturnTrue() {
        boolean exists = breedRepository.existsByName("Labrador");
        
        assertTrue(exists);
    }

    @Test
    void whenExistsByNameNotFound_thenReturnFalse() {
        boolean exists = breedRepository.existsByName("NonExistent");
        
        assertFalse(exists);
    }

    @Test
    void whenFindByIdWithDogs_thenReturnBreedWithDogs() {
        Dog dog = new Dog("Buddy", testBreed, null);
        entityManager.persistAndFlush(dog);
        
        // Refresh the breed to ensure the relationship is loaded
        entityManager.refresh(testBreed);
        
        Optional<Breed> found = breedRepository.findByIdWithDogs(testBreed.getId());
        
        assertTrue(found.isPresent());
        assertEquals(1, found.get().getDogs().size());
        assertEquals("Buddy", found.get().getDogs().iterator().next().getName());
    }

    @Test
    void whenFindAllWithDogs_thenReturnBreedsWithDogs() {
        Dog dog1 = new Dog("Buddy", testBreed, null);
        Breed anotherBreed = new Breed("Poodle");
        Dog dog2 = new Dog("Max", anotherBreed, null);
        
        entityManager.persistAndFlush(dog1);
        entityManager.persistAndFlush(anotherBreed);
        entityManager.persistAndFlush(dog2);
        
        var breeds = breedRepository.findAllWithDogs();
        
        assertEquals(2, breeds.size());
        assertTrue(breeds.stream().anyMatch(b -> b.getName().equals("Labrador")));
        assertTrue(breeds.stream().anyMatch(b -> b.getName().equals("Poodle")));
    }
}
