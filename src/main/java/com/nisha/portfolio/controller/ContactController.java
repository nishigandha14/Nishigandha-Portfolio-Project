package com.nisha.portfolio.controller;

import com.nisha.portfolio.model.ContactForm;
import com.nisha.portfolio.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    @PostMapping("/submitForm")
    public String submitForm(@ModelAttribute ContactForm contactForm) {
        // Save the submitted form to the database
        contactRepository.save(contactForm);
        // Redirect to home with success flag
        return "redirect:/?success";
    }

    @GetMapping("/")
    public String home(@RequestParam(value = "success", required = false) String success, Model model) {
        model.addAttribute("contactForm", new ContactForm());

        if (success != null) {
            model.addAttribute("message", "Your message has been sent successfully!");
        }

        return "index"; // HTML page without `.html`
    }
}
