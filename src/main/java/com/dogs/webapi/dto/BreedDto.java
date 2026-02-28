package com.dogs.webapi.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class BreedDto {
    
    private Long id;
    
    @NotBlank(message = "Breed name is required")
    private String name;
    
    private List<String> subBreeds;
    
    public BreedDto() {}
    
    public BreedDto(String name, List<String> subBreeds) {
        this.name = name;
        this.subBreeds = subBreeds;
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
    
    public List<String> getSubBreeds() {
        return subBreeds;
    }
    
    public void setSubBreeds(List<String> subBreeds) {
        this.subBreeds = subBreeds;
    }
    
    @Override
    public String toString() {
        return "BreedDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", subBreeds=" + subBreeds +
                '}';
    }
}
