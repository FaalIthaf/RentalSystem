package SystemRental.Aplikasi;

import SystemRental.System.*;
import java.util.*;

public class AplikasiRental {

    private final List<Item> items;
    private final List<Customer> customers;
    private final List<Rental> rentals;

    public AplikasiRental() {
        this.items = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public int getCustomerCount() {
        return customers.size();
    }

    public void rentItem(Customer customer, Item item, int rentalDays, Date rentalStartDate, String paymentMethod) {
        Rental rental = new Rental(customer, item, rentalDays, rentalStartDate);
        rental.setPaymentMethod(paymentMethod);
        rentals.add(rental);
        rental.displayRentalDetails();
    }

    public void showAllRentals() {
        rentals.forEach(Rental::displayRentalDetails);
    }

    public void showItems() {
        System.out.println("\n=== Available Items ===");
        for (int i = 0; i < items.size(); i++) {
            System.out.printf("%d. %s%n", (i + 1), items.get(i));
        }
    }

    public void showCustomerRentals(Customer customer) {
        boolean hasRental = false;
        for (Rental rental : rentals) {
            if (rental.getCustomer().equals(customer)) {
                System.out.println("\n--- Customer Info ---");
                System.out.println("Name: " + customer.getName());
                System.out.println("Phone: " + customer.getPhoneNumber().getPhoneNumber());
                rental.displayRentalDetails();
                hasRental = true;
            }
        }
        if (!hasRental) {
            System.out.println("You have no rentals yet.");
        }
    }

    private void displayMenu(Scanner scanner, Customer customer) {
        while (true) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. View Items");
            System.out.println("2. Rent Item");
            System.out.println("3. View My Rentals");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1 -> showItems();
                case 2 -> handleRentalProcess(scanner, customer);
                case 3 -> showCustomerRentals(customer);
                case 4 -> {
                    System.out.println("Thank you for using the Rental System!");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void handleRentalProcess(Scanner scanner, Customer customer) {
        showItems();
        System.out.print("Choose item (number): ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid item number.");
            scanner.nextLine();
            return;
        }

        int itemIndex = scanner.nextInt() - 1;
        scanner.nextLine(); // clear buffer

        if (itemIndex < 0 || itemIndex >= items.size()) {
            System.out.println("Invalid item selection. Please try again.");
            return;
        }

        Item selectedItem = items.get(itemIndex);

        System.out.print("Enter rental days: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.nextLine();
            return;
        }

        int rentalDays = scanner.nextInt();
        scanner.nextLine();

        if (rentalDays <= 0) {
            System.out.println("Rental days must be greater than zero.");
            return;
        }

        System.out.println("\nChoose payment method:");
        System.out.println("1. Cash");
        System.out.println("2. Bank Transfer");
        System.out.println("3. E-Wallet");
        System.out.print("Enter your choice: ");

        int paymentChoice = scanner.nextInt();
        scanner.nextLine();

        String paymentMethod = switch (paymentChoice) {
            case 1 -> "Cash";
            case 2 -> "Bank Transfer";
            case 3 -> "E-Wallet";
            default -> {
                System.out.println("Invalid choice, defaulting to Cash.");
                yield "Cash";
            }
        };

        rentItem(customer, selectedItem, rentalDays, new Date(), paymentMethod);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            AplikasiRental app = new AplikasiRental();

            // Menambahkan item
            app.addItem(new Item("A001", "Brio", 250_000));
            app.addItem(new Item("A002", "Jazz", 200_000));
            app.addItem(new Item("B001", "Pajero Sport", 500_000));
            app.addItem(new Item("B002", "Fortuner", 500_000));

            // Input data customer
            System.out.print("Welcome to the Rental System!\nEnter your name to proceed: ");
            String customerName = scanner.nextLine().trim();

            String phoneNumber;
            while (true) {
                System.out.print("Enter your phone number : ");
                phoneNumber = scanner.nextLine().trim();
                if (phoneNumber.matches("\\d+")) {
                    break;
                } else {
                    System.out.println("Invalid input. Please enter digits only.");
                }
            }

            Customer customer = new Customer(
                    "C" + (app.getCustomerCount() + 1),
                    customerName,
                    new PhoneNumber(phoneNumber)
            );

            app.addCustomer(customer);

            System.out.println("Hello, " + customerName + "! You can now rent items.");
            app.displayMenu(scanner, customer);
        }
    }
}
