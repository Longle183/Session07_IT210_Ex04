package com.restaurant.ex4.controller;

import com.restaurant.ex4.dto.FoodDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FoodController.class)
public class FoodControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testFormAddFood() throws Exception {
        mockMvc.perform(get("/food"))
                .andExpect(status().isOk())
                .andExpect(view().name("form-add"))
                .andExpect(model().attributeExists("foodDTO"));
    }

    @Test
    public void testAddFood() throws Exception {
        mockMvc.perform(post("/food/add")
                .param("name", "Test Food")
                .param("category", "Món chính")
                .param("price", "25000"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/food/food-detail"));
    }
}
