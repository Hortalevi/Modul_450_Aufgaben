package ch.tbz.m450.repository;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Date;

@DataJpaTest
public class AddressRepositoryTest {

    @Autowired
    private AddressRepository repository;

    @Test
    public void saveAndFindAddressTest() {
        Address address = new Address(1, "Max", "Meier", "0791234567", new Date());

        repository.save(address);

        Address result = repository.findById(1).orElseThrow();

        assertEquals("Max", result.getFirstname());
        assertEquals("Meier", result.getLastname());
    }
}