package SystemRental.System;

import java.text.DecimalFormat;
import java.util.Objects;

public class Item {
    private final String itemId;
    private final String name;
    private final double pricePerDay;

    public Item(String itemId, String name, double pricePerDay) {
        if (itemId == null || itemId.trim().isEmpty()) {
            throw new IllegalArgumentException("Item ID cannot be null or empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be null or empty.");
        }
        if (pricePerDay < 0) {
            throw new IllegalArgumentException("Price per day cannot be negative.");
        }

        this.itemId = itemId.trim();
        this.name = name.trim();
        this.pricePerDay = pricePerDay;
    }

    public String getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public String getFormattedPrice() {
        DecimalFormat df = new DecimalFormat("#,###.00");
        return "Rp " + df.format(pricePerDay);
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s per day)", itemId, name, getFormattedPrice());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Item)) return false;
        Item other = (Item) obj;
        return Objects.equals(itemId, other.itemId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemId);
    }
}
