package com.example;

public class BenutzerService {

    private final EmailService emailService;

    public BenutzerService(EmailService emailService) {
        this.emailService = emailService;
    }

    public String begruessung(String name) {
        return "Hallo " + name;
    }

    public void registrieren(String name) {
        emailService.sendeEmail("Willkommen " + name);
    }
}