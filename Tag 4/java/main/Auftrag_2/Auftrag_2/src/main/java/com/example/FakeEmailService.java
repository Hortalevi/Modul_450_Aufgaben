package com.example;

public class FakeEmailService extends EmailService {

    private String nachricht;

    @Override
    public void sendeEmail(String nachricht) {

        // Fake: Speichert die Nachricht lokal,
        // anstatt eine echte E-Mail zu versenden.
        this.nachricht = nachricht;
    }

    public String getNachricht() {
        return nachricht;
    }
}