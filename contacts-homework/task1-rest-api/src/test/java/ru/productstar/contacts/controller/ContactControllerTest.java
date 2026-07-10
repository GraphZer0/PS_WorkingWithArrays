package ru.productstar.contacts.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import ru.productstar.contacts.model.Contact;
import ru.productstar.contacts.service.ContactService;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ContactControllerTest {
    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    ContactService contactService;

    @BeforeEach
    void setUp() {
        contactService.clear();
    }

    @Test
    void shouldCreateContact() throws Exception {
        Contact contact = new Contact(null, "Иван", "Петров",
                "+79990001122", "ivan@example.com");

        mockMvc.perform(post("/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(contact)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void shouldGetAllContacts() throws Exception {
        contactService.create(new Contact(null, "Иван", "Петров",
                "+79990001122", "ivan@example.com"));

        mockMvc.perform(get("/contacts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test
    void shouldGetContactById() throws Exception {
        Contact saved = contactService.create(new Contact(null, "Анна", "Смирнова",
                "+79990002233", "anna@example.com"));

        mockMvc.perform(get("/contact/{id}", saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastName").value("Смирнова"));
    }

    @Test
    void shouldUpdateContact() throws Exception {
        Contact saved = contactService.create(new Contact(null, "Иван", "Петров",
                "+79990001122", "ivan@example.com"));
        Contact update = new Contact(null, "Иван", "Сидоров",
                "+79995556677", "new@example.com");

        mockMvc.perform(put("/contacts/{id}", saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(update)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastName").value("Сидоров"));
    }
}
