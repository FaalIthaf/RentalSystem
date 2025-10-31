package SystemRental.System;

import java.util.Objects;

public class Customer {
    private final String customerId;
    private final String name;
    private final PhoneNumber phoneNumber;

    public Customer(String customerId, String name, PhoneNumber phoneNumber) {
        if (customerId == null || customerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be null or empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be null or empty.");
        }
        if (phoneNumber == null) {
            throw new IllegalArgumentException("Phone number cannot be null.");
        }

        this.customerId = customerId.trim();
        this.name = name.trim();
        this.phoneNumber = phoneNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public PhoneNumber getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s)", customerId, name, phoneNumber);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Customer)) return false;
        Customer other = (Customer) obj;
        return Objects.equals(customerId, other.customerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customerId);
    }
}
