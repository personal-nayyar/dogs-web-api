package com.dogs.webapi.controller;

import com.dogs.webapi.dto.DogDto;
import com.dogs.webapi.service.DogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DogController.class)
class DogControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DogService dogService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void whenGetAllDogs_thenReturnDogList() throws Exception {
        DogDto dog1 = new DogDto("Buddy", "Labrador", null);
        dog1.setId(1L);
        DogDto dog2 = new DogDto("Max", "Poodle", "Miniature");
        dog2.setId(2L);
        
        List<DogDto> dogs = Arrays.asList(dog1, dog2);
        when(dogService.getAllDogs()).thenReturn(dogs);

        mockMvc.perform(get("/api/dogs"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Buddy"))
                .andExpect(jsonPath("$[0].breed").value("Labrador"))
                .andExpect(jsonPath("$[1].name").value("Max"))
                .andExpect(jsonPath("$[1].breed").value("Poodle"));
    }

    @Test
    void whenGetDogById_thenReturnDog() throws Exception {
        DogDto dog = new DogDto("Buddy", "Labrador", null);
        dog.setId(1L);
        
        when(dogService.getDogById(1L)).thenReturn(dog);

        mockMvc.perform(get("/api/dogs/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Buddy"))
                .andExpect(jsonPath("$.breed").value("Labrador"));
    }

    @Test
    void whenGetDogsByBreed_thenReturnDogList() throws Exception {
        DogDto dog1 = new DogDto("Buddy", "Labrador", null);
        dog1.setId(1L);
        DogDto dog2 = new DogDto("Max", "Labrador", "Golden");
        dog2.setId(2L);
        
        List<DogDto> dogs = Arrays.asList(dog1, dog2);
        when(dogService.getDogsByBreed("Labrador")).thenReturn(dogs);

        mockMvc.perform(get("/api/dogs/breed/Labrador"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].breed").value("Labrador"))
                .andExpect(jsonPath("$[1].breed").value("Labrador"));
    }

    @Test
    void whenGetDogsByBreedAndSubBreed_thenReturnDogList() throws Exception {
        DogDto dog = new DogDto("Max", "Labrador", "Golden");
        dog.setId(1L);
        
        List<DogDto> dogs = Arrays.asList(dog);
        when(dogService.getDogsByBreedAndSubBreed("Labrador", "Golden")).thenReturn(dogs);

        mockMvc.perform(get("/api/dogs/breed/Labrador/subbreed/Golden"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].breed").value("Labrador"))
                .andExpect(jsonPath("$[0].subBreed").value("Golden"));
    }

    @Test
    void whenSearchDogsByName_thenReturnDogList() throws Exception {
        DogDto dog = new DogDto("Buddy", "Labrador", null);
        dog.setId(1L);
        
        List<DogDto> dogs = Arrays.asList(dog);
        when(dogService.searchDogsByName("buddy")).thenReturn(dogs);

        mockMvc.perform(get("/api/dogs/search?name=buddy"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Buddy"));
    }

    @Test
    void whenCreateDog_thenReturnCreatedDog() throws Exception {
        DogDto newDog = new DogDto("Buddy", "Labrador", null);
        DogDto createdDog = new DogDto("Buddy", "Labrador", null);
        createdDog.setId(1L);
        
        when(dogService.createDog(any(DogDto.class))).thenReturn(createdDog);

        mockMvc.perform(post("/api/dogs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newDog)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Buddy"))
                .andExpect(jsonPath("$.breed").value("Labrador"));
    }

    @Test
    void whenUpdateDog_thenReturnUpdatedDog() throws Exception {
        DogDto updateDog = new DogDto("Updated Buddy", "Labrador", "Golden");
        DogDto updatedDog = new DogDto("Updated Buddy", "Labrador", "Golden");
        updatedDog.setId(1L);
        
        when(dogService.updateDog(anyLong(), any(DogDto.class))).thenReturn(updatedDog);

        mockMvc.perform(put("/api/dogs/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDog)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated Buddy"))
                .andExpect(jsonPath("$.subBreed").value("Golden"));
    }

    @Test
    void whenDeleteDog_thenReturnNoContent() throws Exception {
        doNothing().when(dogService).deleteDog(1L);

        mockMvc.perform(delete("/api/dogs/1"))
                .andExpect(status().isNoContent());

        verify(dogService, times(1)).deleteDog(1L);
    }
}
