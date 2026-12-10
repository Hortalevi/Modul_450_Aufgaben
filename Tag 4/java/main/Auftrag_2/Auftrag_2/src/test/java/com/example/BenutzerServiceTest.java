package com.example;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BenutzerServiceTest {

    @Test
    public void spyTest() {
        // Ein Spy führt echte Methoden aus und überwacht deren Aufrufe.
        EmailService spy = Mockito.spy(new EmailService());

        BenutzerService service = new BenutzerService(spy);
        service.registrieren("Max");

        // Überprüft, ob die Methode aufgerufen wurde.
        Mockito.verify(spy).sendeEmail("Willkommen Max");
    }

    @Test
    public void dummyTest() {
        // Ein Dummy dient als Platzhalter für den Konstruktor.
        EmailService dummy = Mockito.mock(EmailService.class);

        BenutzerService service = new BenutzerService(dummy);

        assertEquals("Hallo Max", service.begruessung("Max"));
        Mockito.verifyNoInteractions(dummy);
    }

    @Test
    public void fakeTest() {
        // Der Fake speichert Nachrichten, statt E-Mails zu versenden.
        FakeEmailService fake = new FakeEmailService();

        BenutzerService service = new BenutzerService(fake);
        service.registrieren("Max");

        assertEquals("Willkommen Max", fake.getNachricht());
    }
}