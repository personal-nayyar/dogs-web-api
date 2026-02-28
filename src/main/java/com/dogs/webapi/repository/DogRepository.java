package com.dogs.webapi.repository;

import com.dogs.webapi.entity.Dog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DogRepository extends JpaRepository<Dog, Long> {
    
    List<Dog> findByBreedName(String breedName);
    
    List<Dog> findByBreedNameAndSubBreed(String breedName, String subBreed);
    
    List<Dog> findByNameContainingIgnoreCase(String name);
    
    @Query("SELECT d FROM Dog d LEFT JOIN FETCH d.breed WHERE d.id = :id")
    Optional<Dog> findByIdWithBreed(@Param("id") Long id);
    
    @Query("SELECT d FROM Dog d LEFT JOIN FETCH d.breed")
    List<Dog> findAllWithBreed();
    
    boolean existsByNameAndBreedName(String name, String breedName);
    
    @Query("SELECT COUNT(d) FROM Dog d WHERE d.breed.name = :breedName")
    long countByBreedName(@Param("breedName") String breedName);
}
