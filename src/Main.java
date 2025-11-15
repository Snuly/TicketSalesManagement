import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final TicketManager manager = new TicketManager();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            String input = scanner.nextLine().trim();

            int option;
            try {
                option = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid option! Please choose one of the offered options.");
                continue;
            }

            switch (option) {
                case 1 -> {
                    addTicket();
                    pause();
                }
                case 2 -> {
                    updateTicket();
                    pause();
                }
                case 3 -> {
                    deleteTicket();
                    pause();
                }
                case 4 -> {
                    listTickets();
                    pause();
                }
                case 5 -> {
                    calculateTotalSales();
                    pause();
                }
                case 6 -> {
                    calculateAveragePrice();
                    pause();
                }
                case 7 -> {
                    findMaximumPrice();
                    pause();
                }
                case 8 -> {
                    findMinimumPrice();
                    pause();
                }
                case 9 -> {
                    System.out.println("Exiting program...");
                    running = false;
                }
                default -> System.out.println("Invalid option! Please choose one of the offered options.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\nTicket Sales Management System:");
        System.out.println("1. Add Ticket Price");
        System.out.println("2. Update Ticket Price");
        System.out.println("3. Delete Ticket Price");
        System.out.println("4. List Ticket Prices");
        System.out.println("5. Calculate Total Sales");
        System.out.println("6. Calculate Average Price");
        System.out.println("7. Find Maximum Price");
        System.out.println("8. Find Minimum Price");
        System.out.println("9. Exit");
        System.out.print("\nChoose an option: ");
    }

    private static void addTicket() {
        System.out.print("Enter ticket price to add: ");
        Double price = readDouble();
        if (price == null) {
            System.out.println("Invalid price! Operation cancelled.");
            return;
        }
        if (manager.addPrice(price)) {
            System.out.println("Ticket price added.");
        } else {
            System.out.println("Invalid price! Price must be non-negative.");
        }
    }

    private static void updateTicket() {
        if (manager.count() == 0) {
            System.out.println("No ticket prices to update.");
            return;
        }
        System.out.print("Enter the index of the ticket price to update: ");
        Integer idx = readInt();
        if (idx == null) {
            System.out.println("Invalid index!");
            return;
        }
        if (!manager.isValidIndex(idx)) {
            System.out.println("Invalid index!");
            return;
        }
        System.out.print("Enter the new ticket price: ");
        Double newPrice = readDouble();
        if (newPrice == null) {
            System.out.println("Invalid price! Operation cancelled.");
            return;
        }
        manager.updatePrice(idx, newPrice);
        System.out.println("Ticket price updated.");
    }

    private static void deleteTicket() {
        if (manager.count() == 0) {
            System.out.println("No ticket prices to delete.");
            return;
        }
        System.out.print("Enter the index of the ticket price to delete: ");
        Integer idx = readInt();
        if (idx == null) {
            System.out.println("Invalid index!");
            return;
        }
        if (!manager.isValidIndex(idx)) {
            System.out.println("Invalid index!");
            return;
        }
        manager.deletePrice(idx);
        System.out.println("Ticket price deleted.");
    }

    private static void listTickets() {
        List<Double> prices = manager.listPrices();
        System.out.println("Ticket Prices:");
        if (prices.isEmpty()) {
            System.out.println("No ticket prices available.");
            return;
        }
        for (int i = 0; i < prices.size(); i++) {
            System.out.println(i + ": $" + prices.get(i));
        }
    }

    private static void calculateTotalSales() {
        double total = manager.totalSales();
        System.out.println("Total Sales: $" + total);
    }

    private static void calculateAveragePrice() {
        double avg = manager.averagePrice();
        if (Double.isNaN(avg)) {
            System.out.println("Average Ticket Price: no prices available.");
        } else {
            System.out.println("Average Ticket Price: " + avg);
        }
    }

    private static void findMaximumPrice() {
        double max = manager.maxPrice();
        if (Double.isNaN(max)) {
            System.out.println("Maximum Ticket Price: no prices available.");
        } else {
            System.out.println("Maximum Ticket Price: $" + max);
        }
    }

    private static void findMinimumPrice() {
        double min = manager.minPrice();
        if (Double.isNaN(min)) {
            System.out.println("Minimum Ticket Price: no prices available.");
        } else {
            System.out.println("Minimum Ticket Price: $" + min);
        }
    }

    // Read int
    private static Integer readInt() {
        String s = scanner.nextLine().trim();
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    // Read double
    private static Double readDouble() {
        String s = scanner.nextLine().trim();
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static void pause() {
        System.out.println("Press Enter to continue...");
        scanner.nextLine();
    }
}
