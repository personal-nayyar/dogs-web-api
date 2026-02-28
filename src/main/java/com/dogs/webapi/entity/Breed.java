package com.dogs.webapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "breeds")
public class Breed {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Breed name is required")
    @Column(name = "name", nullable = false, unique = true)
    private String name;
    
    @OneToMany(mappedBy = "breed", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<Dog> dogs = new HashSet<>();
    
    public Breed() {}
    
    public Breed(String name) {
        this.name = name;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Set<Dog> getDogs() {
        return dogs;
    }
    
    public void setDogs(Set<Dog> dogs) {
        this.dogs = dogs;
    }
    
    public void addDog(Dog dog) {
        dogs.add(dog);
        dog.setBreed(this);
    }
    
    public void removeDog(Dog dog) {
        dogs.remove(dog);
        dog.setBreed(null);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Breed)) return false;
        Breed breed = (Breed) o;
        return name != null && name.equals(breed.name);
    }
    
    @Override
    public int hashCode() {
        return name != null ? name.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "Breed{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
