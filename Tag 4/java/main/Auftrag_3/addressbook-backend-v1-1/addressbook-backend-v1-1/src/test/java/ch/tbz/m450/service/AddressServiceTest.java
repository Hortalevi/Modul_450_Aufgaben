package ch.tbz.m450.service;

import ch.tbz.m450.repository.Address;
import ch.tbz.m450.repository.AddressRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AddressServiceTest {

    private AddressRepository repository;
    private AddressService service;
    private Address address;

    @BeforeEach
    public void setUp() {
        repository = Mockito.mock(AddressRepository.class);
        service = new AddressService(repository);

        address = new Address(1, "Max", "Meier", "0791234567", new Date());
    }

    @Test
    public void saveAddressTest() {
        Mockito.when(repository.save(address)).thenReturn(address);

        assertEquals(address, service.save(address));

        Mockito.verify(repository).save(address);
    }

    //Diesen Abschnitt wurde mit Claude Code gemacht.
    @Test
    public void getAllAddressesTest() {
        Address second = new Address(2, "Anna", "Bauer", "0781234567", new Date());

        Mockito.when(repository.findAll())
                .thenReturn(List.of(address, second));

        List<Address> result = service.getAll();

        assertEquals(2, result.size());
        assertEquals(second, result.get(0));
        assertEquals(address, result.get(1));
    }

    @Test
    public void getAddressTest() {
        Mockito.when(repository.findById(1))
                .thenReturn(Optional.of(address));

        assertEquals(Optional.of(address), service.getAddress(1));
    }

    @Test
    public void addressNotFoundTest() {
        Mockito.when(repository.findById(99))
                .thenReturn(Optional.empty());

        assertTrue(service.getAddress(99).isEmpty());
    }
}