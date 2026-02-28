package com.dogs.webapi.dto;

import jakarta.validation.constraints.NotBlank;

public class DogDto {
    
    private Long id;
    
    @NotBlank(message = "Dog name is required")
    private String name;
    
    @NotBlank(message = "Breed name is required")
    private String breed;
    
    private String subBreed;
    
    public DogDto() {}
    
    public DogDto(String name, String breed, String subBreed) {
        this.name = name;
        this.breed = breed;
        this.subBreed = subBreed;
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
    
    public String getBreed() {
        return breed;
    }
    
    public void setBreed(String breed) {
        this.breed = breed;
    }
    
    public String getSubBreed() {
        return subBreed;
    }
    
    public void setSubBreed(String subBreed) {
        this.subBreed = subBreed;
    }
    
    @Override
    public String toString() {
        return "DogDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", breed='" + breed + '\'' +
                ", subBreed='" + subBreed + '\'' +
                '}';
    }
}
