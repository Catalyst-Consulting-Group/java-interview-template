package com.catalyst.midlevel.test.controller;

import com.catalyst.midlevel.controller.HomeController;
import com.catalyst.midlevel.model.WelcomeMessage;
import com.catalyst.midlevel.repository.WelcomeMessageRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.ArrayList;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HomeController.class)
public class HomeControllerTests {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WelcomeMessageRepository repository;


    @Test
    void homeShouldReturnOk() throws Exception {
        when(repository.findAll()).thenReturn(new ArrayList<WelcomeMessage>());

        mockMvc.perform(MockMvcRequestBuilders.get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"))
                .andExpect(model().attributeExists("welcomeMessages"));
    }
}
