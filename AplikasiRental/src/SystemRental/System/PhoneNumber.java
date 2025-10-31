package SystemRental.System;

public class PhoneNumber {

    private final String phoneNumber;

    public PhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty or null.");
        }
        this.phoneNumber = phoneNumber.trim();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public boolean isValid() {
        return phoneNumber.matches("[+\\d\\s-]+");
    }

    @Override
    public String toString() {
        return phoneNumber;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof PhoneNumber)) return false;
        PhoneNumber other = (PhoneNumber) obj;
        return phoneNumber.equals(other.phoneNumber);
    }

    @Override
    public int hashCode() {
        return phoneNumber.hashCode();
    }
}
