package ch.tbz.m450.util;

import ch.tbz.m450.repository.Address;

import java.util.Comparator;

public class AddressComparator implements Comparator<Address> {

    //Diesen Abschnitt wurde teilweise mit Claude Code gemacht.
    @Override
    public int compare(Address a1, Address a2) {
        return Comparator.comparing(Address::getLastname)
                .thenComparing(Address::getFirstname)
                .thenComparing(Address::getPhonenumber)
                .thenComparing(Address::getRegistrationDate)
                .thenComparingInt(Address::getId)
                .compare(a1, a2);
    }
}
