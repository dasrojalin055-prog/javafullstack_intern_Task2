package com.example.contactform.controller;

import com.example.contactform.entity.Contact;
import com.example.contactform.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/submit")
    public String submit(@RequestParam String name,
                         @RequestParam String email,
                         @RequestParam String message,
                         Model model) {

        Contact contact = new Contact();
        contact.setName(name);
        contact.setEmail(email);
        contact.setMessage(message);

        contactRepository.save(contact);

        model.addAttribute("msg", "Data Saved Successfully!");

        return "index";
    }

    @GetMapping("/contacts")
    @ResponseBody
    public java.util.List<Contact> getContacts() {
        return contactRepository.findAll();
    }
}