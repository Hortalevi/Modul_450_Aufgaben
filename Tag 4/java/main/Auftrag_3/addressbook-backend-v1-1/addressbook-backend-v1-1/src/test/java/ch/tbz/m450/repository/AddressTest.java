package ch.tbz.m450.repository;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

public class AddressTest {

    private Address address;
    private Date date;

    @BeforeEach
    public void setUp() {
        date = new Date();
        address = new Address(1, "Max", "Meier", "0791234567", date);
    }

    //Diesen Abschnitt wurde mit Claude Code gemacht.
    @Test
    public void createAddressTest() {
        assertEquals(1, address.getId());
        assertEquals("Max", address.getFirstname());
        assertEquals("Meier", address.getLastname());
        assertEquals("0791234567", address.getPhonenumber());
        assertEquals(date, address.getRegistrationDate());
    }

    //Diesen Abschnitt wurde mit Claude Code gemacht.
    @Test
    public void changeAddressTest() {
        address.setId(2);
        address.setFirstname("Anna");
        address.setLastname("Müller");
        address.setPhonenumber("0781234567");
        address.setRegistrationDate(date);

        assertEquals(2, address.getId());
        assertEquals("Anna", address.getFirstname());
        assertEquals("Müller", address.getLastname());
        assertEquals("0781234567", address.getPhonenumber());
        assertEquals(date, address.getRegistrationDate());
    }

    @Test
    public void emptyAddressTest() {
        Address empty = new Address();

        assertEquals(0, empty.getId());
        assertNull(empty.getFirstname());
    }
}