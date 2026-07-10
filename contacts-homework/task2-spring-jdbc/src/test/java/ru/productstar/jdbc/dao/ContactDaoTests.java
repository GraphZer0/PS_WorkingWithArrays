package ru.productstar.jdbc.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ScriptUtils;
import ru.productstar.jdbc.config.JdbcConfig;
import ru.productstar.jdbc.model.Contact;

import javax.sql.DataSource;
import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.*;

class ContactDaoTests {
    private AnnotationConfigApplicationContext context;
    private ContactDao contactDao;

    @BeforeEach
    void setUp() throws Exception {
        if (context != null) {
            context.close();
        }

        context = new AnnotationConfigApplicationContext(JdbcConfig.class);
        contactDao = context.getBean(ContactDao.class);

        DataSource dataSource = context.getBean(DataSource.class);
        try (Connection connection = dataSource.getConnection()) {
            ScriptUtils.executeSqlScript(connection,
                    new ClassPathResource("schema-h2.sql"));
        }
    }

    @Test
    void shouldAddContactWithGeneratedId() {
        Contact saved = contactDao.add(new Contact(
                "Иван", "Петров", "+79990001122", "ivan@example.com"));

        assertNotNull(saved.getId());
    }

    @Test
    void shouldFindAllContacts() {
        contactDao.add(new Contact("Иван", "Петров",
                "+79990001122", "ivan@example.com"));
        contactDao.add(new Contact("Анна", "Смирнова",
                "+79990002233", "anna@example.com"));

        assertEquals(2, contactDao.findAll().size());
    }

    @Test
    void shouldFindContactById() {
        Contact saved = contactDao.add(new Contact(
                "Анна", "Смирнова", "+79990002233", "anna@example.com"));

        Contact found = contactDao.findById(saved.getId()).orElseThrow();

        assertEquals("Анна", found.getFirstName());
    }

    @Test
    void shouldUpdatePhone() {
        Contact saved = contactDao.add(new Contact(
                "Иван", "Петров", "+79990001122", "ivan@example.com"));

        assertTrue(contactDao.updatePhone(saved.getId(), "+79995556677"));
        assertEquals("+79995556677",
                contactDao.findById(saved.getId()).orElseThrow().getPhone());
    }

    @Test
    void shouldUpdateEmail() {
        Contact saved = contactDao.add(new Contact(
                "Иван", "Петров", "+79990001122", "ivan@example.com"));

        assertTrue(contactDao.updateEmail(saved.getId(), "new@example.com"));
        assertEquals("new@example.com",
                contactDao.findById(saved.getId()).orElseThrow().getEmail());
    }

    @Test
    void shouldDeleteContact() {
        Contact saved = contactDao.add(new Contact(
                "Иван", "Петров", "+79990001122", "ivan@example.com"));

        assertTrue(contactDao.deleteById(saved.getId()));
        assertTrue(contactDao.findById(saved.getId()).isEmpty());
    }
}
