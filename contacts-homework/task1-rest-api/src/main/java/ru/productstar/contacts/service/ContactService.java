package ru.productstar.contacts.service;

import org.springframework.stereotype.Service;
import ru.productstar.contacts.model.Contact;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ContactService {
    private final List<Contact> contacts = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public synchronized List<Contact> findAll() {
        return new ArrayList<>(contacts);
    }

    public synchronized Optional<Contact> findById(long contactId) {
        return contacts.stream()
                .filter(contact -> contact.getId().equals(contactId))
                .findFirst();
    }

    public synchronized Contact create(Contact contact) {
        Contact saved = new Contact(
                idGenerator.getAndIncrement(),
                contact.getFirstName(),
                contact.getLastName(),
                contact.getPhone(),
                contact.getEmail()
        );
        contacts.add(saved);
        return saved;
    }

    public synchronized Optional<Contact> update(long contactId, Contact newData) {
        return findById(contactId).map(existing -> {
            existing.setFirstName(newData.getFirstName());
            existing.setLastName(newData.getLastName());
            existing.setPhone(newData.getPhone());
            existing.setEmail(newData.getEmail());
            return existing;
        });
    }

    public synchronized void clear() {
        contacts.clear();
        idGenerator.set(1);
    }
}
