package ru.productstar.jdbc.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import ru.productstar.jdbc.model.Contact;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class ContactDao {
    private static final RowMapper<Contact> CONTACT_ROW_MAPPER = (rs, rowNum) ->
            new Contact(
                    rs.getLong("id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("phone"),
                    rs.getString("email")
            );

    private final JdbcTemplate jdbcTemplate;

    public ContactDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Contact> findAll() {
        return jdbcTemplate.query(
                "SELECT id, first_name, last_name, phone, email FROM contacts ORDER BY id",
                CONTACT_ROW_MAPPER
        );
    }

    public Optional<Contact> findById(long contactId) {
        return jdbcTemplate.query(
                "SELECT id, first_name, last_name, phone, email FROM contacts WHERE id = ?",
                CONTACT_ROW_MAPPER,
                contactId
        ).stream().findFirst();
    }

    public Contact add(Contact contact) {
        String sql = "INSERT INTO contacts (first_name, last_name, phone, email) VALUES (?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        int rows = jdbcTemplate.update(connection -> {
            PreparedStatement statement =
                    connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, contact.getFirstName());
            statement.setString(2, contact.getLastName());
            statement.setString(3, contact.getPhone());
            statement.setString(4, contact.getEmail());
            return statement;
        }, keyHolder);

        if (rows != 1 || keyHolder.getKey() == null) {
            throw new IllegalStateException("Не удалось сохранить контакт");
        }

        contact.setId(keyHolder.getKey().longValue());
        return contact;
    }

    public boolean updatePhone(long contactId, String phone) {
        return jdbcTemplate.update(
                "UPDATE contacts SET phone = ? WHERE id = ?",
                phone,
                contactId
        ) == 1;
    }

    public boolean updateEmail(long contactId, String email) {
        return jdbcTemplate.update(
                "UPDATE contacts SET email = ? WHERE id = ?",
                email,
                contactId
        ) == 1;
    }

    public boolean deleteById(long contactId) {
        return jdbcTemplate.update(
                "DELETE FROM contacts WHERE id = ?",
                contactId
        ) == 1;
    }
}
