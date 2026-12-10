package ch.tbz.m450.controller;

import ch.tbz.m450.repository.Address;
import ch.tbz.m450.service.AddressService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class AddressControllerTest {

    private AddressService service;
    private AddressController controller;
    private Address address;

    @BeforeEach
    public void setUp() {
        service = Mockito.mock(AddressService.class);
        controller = new AddressController(service);

        address = new Address(1, "Max", "Meier", "0791234567", new Date());
    }

    @Test
    public void createAddressTest() {
        Mockito.when(service.save(address)).thenReturn(address);

        ResponseEntity<Address> response = controller.createAddress(address);

        assertEquals(201, response.getStatusCode().value());
        assertEquals(address, response.getBody());
    }

    @Test
    public void getAddressesTest() {
        Mockito.when(service.getAll()).thenReturn(List.of(address));

        ResponseEntity<List<Address>> response = controller.getAddresses();

        assertEquals(200, response.getStatusCode().value());
        assertEquals(List.of(address), response.getBody());
    }

    @Test
    public void getAddressTest() {
        Mockito.when(service.getAddress(1))
                .thenReturn(Optional.of(address));

        ResponseEntity<Address> response = controller.getAddress(1);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(address, response.getBody());
    }

    @Test
    public void addressNotFoundTest() {
        Mockito.when(service.getAddress(99))
                .thenReturn(Optional.empty());

        ResponseEntity<Address> response = controller.getAddress(99);

        assertEquals(404, response.getStatusCode().value());
        assertNull(response.getBody());
    }
}