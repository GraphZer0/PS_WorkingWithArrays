package ru.productstar.contacts.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.productstar.contacts.model.Contact;
import ru.productstar.contacts.service.ContactService;

import java.util.List;

@RestController
public class ContactController {
    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("/contacts")
    public List<Contact> getAllContacts() {
        return contactService.findAll();
    }

    @GetMapping("/contact/{contactId}")
    public ResponseEntity<Contact> getContactById(@PathVariable long contactId) {
        return contactService.findById(contactId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/contacts")
    public ResponseEntity<Contact> createContact(@Valid @RequestBody Contact contact) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(contactService.create(contact));
    }

    @PutMapping("/contacts/{contactId}")
    public ResponseEntity<Contact> updateContact(
            @PathVariable long contactId,
            @Valid @RequestBody Contact contact) {
        return contactService.update(contactId, contact)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
