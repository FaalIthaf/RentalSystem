package SystemRental.System;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Rental {
    private Customer customer;
    private Item item;
    private int rentalDays;
    private Date rentalStartDate;
    private String paymentMethod;

    // Konstruktor
    public Rental(Customer customer, Item item, int rentalDays, Date rentalStartDate) {
        this.customer = customer;
        this.item = item;
        this.rentalDays = rentalDays;
        this.rentalStartDate = rentalStartDate;
    }

    // Getter & Setter
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }

    public Date getRentalStartDate() {
        return rentalStartDate;
    }

    public void setRentalStartDate(Date rentalStartDate) {
        this.rentalStartDate = rentalStartDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getTotalCost() {
        return item.getPricePerDay() * rentalDays;
    }

    // Format tanggal agar lebih mudah dibaca
    private String formatDate(Date date) {
        if (date == null) return "N/A";
        return new SimpleDateFormat("dd-MM-yyyy").format(date);
    }

    // Tampilkan detail rental dengan format rapi
    public void displayRentalDetails() {
        System.out.println("\n=== Rental Details ===");
        System.out.println("Customer ID   : " + customer.getCustomerId());
        System.out.println("Name          : " + customer.getName());
        System.out.println("Phone         : " + customer.getPhoneNumber().getPhoneNumber());
        System.out.println(String.format("Item          : %s (%s)", item.getName(), item.getItemId()));
        System.out.println(String.format("Price/Day     : Rp%,.0f", item.getPricePerDay()));
        System.out.println(String.format("Days Rented   : %d", rentalDays));
        System.out.println(String.format("Start Date    : %s", formatDate(rentalStartDate)));
        System.out.println(String.format("Total Cost    : Rp%,.0f", getTotalCost()));
        System.out.println(String.format("Payment       : %s", paymentMethod != null ? paymentMethod : "Not Set"));
        System.out.println("========================");
    }

    @Override
    public String toString() {
        return String.format("Rental[Customer=%s, Item=%s, Days=%d, Total=Rp%,.0f]",
                customer.getName(), item.getName(), rentalDays, getTotalCost());
    }
}
