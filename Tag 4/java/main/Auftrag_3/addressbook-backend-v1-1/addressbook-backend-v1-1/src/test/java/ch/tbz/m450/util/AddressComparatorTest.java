package ch.tbz.m450.util;

import ch.tbz.m450.repository.Address;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AddressComparatorTest {

    private AddressComparator comparator;
    private Address a1;
    private Address a2;

    @BeforeEach
    public void setUp() {
        comparator = new AddressComparator();

        a1 = new Address(1, "Max", "Meier", "0791234567", new Date(1000));
        a2 = new Address(1, "Max", "Meier", "0791234567", new Date(1000));
    }

    @Test
    public void smallerLastnameTest() {
        a1.setLastname("Bauer");

        assertTrue(comparator.compare(a1, a2) < 0);
    }

    @Test
    public void greaterLastnameTest() {
        a1.setLastname("Weber");

        assertTrue(comparator.compare(a1, a2) > 0);
    }

    @Test
    public void compareFirstnameTest() {
        a1.setFirstname("Anna");

        assertTrue(comparator.compare(a1, a2) < 0);
    }

    @Test
    public void comparePhonenumberTest() {
        a1.setPhonenumber("0781234567");

        assertTrue(comparator.compare(a1, a2) < 0);
    }

    @Test
    public void compareRegistrationDateTest() {
        a1.setRegistrationDate(new Date(500));

        assertTrue(comparator.compare(a1, a2) < 0);
    }

    @Test
    public void compareIdTest() {
        a1.setId(2);

        assertTrue(comparator.compare(a1, a2) > 0);
    }

    @Test
    public void equalAddressesTest() {
        assertEquals(0, comparator.compare(a1, a2));
    }
}