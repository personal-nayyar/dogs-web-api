package com.dogs.webapi.repository;

import com.dogs.webapi.entity.Breed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BreedRepository extends JpaRepository<Breed, Long> {
    
    Optional<Breed> findByName(String name);
    
    boolean existsByName(String name);
    
    @Query("SELECT b FROM Breed b LEFT JOIN FETCH b.dogs WHERE b.id = :id")
    Optional<Breed> findByIdWithDogs(Long id);
    
    @Query("SELECT b FROM Breed b LEFT JOIN FETCH b.dogs")
    java.util.List<Breed> findAllWithDogs();
}
