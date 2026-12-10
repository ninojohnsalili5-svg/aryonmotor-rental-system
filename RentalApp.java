import java.util.Scanner;

public class RentalApp {

    public static void main(String[] args) {
        Equipment[] items = EquipmentData.loadSampleData();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Equipment Rental System ===");

        while (running) {
            System.out.println();
            System.out.println("[1] View equipment");
            System.out.println("[2] Rent");
            System.out.println("[0] Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    viewEquipment(items);
                    break;
                case "2":
                    rentEquipment(items, scanner);
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please enter 1, 2, or 0.");
                    break;
            }
        }

        System.out.println("Thank you. Goodbye!");
        scanner.close();
    }

    private static void viewEquipment(Equipment[] items) {
        System.out.println();
        EquipmentData.displayAll(items);
    }

    private static void rentEquipment(Equipment[] items, Scanner scanner) {
        System.out.println();
        EquipmentData.displayAll(items);

        // Keep asking until the ID exists and the item is not already rented.
        Equipment chosen = null;
        while (chosen == null) {
            System.out.print("Enter the Equipment ID to rent: ");
            String id = scanner.nextLine().trim();
            Equipment found = findById(items, id);

            if (found == null) {
                System.out.println("No equipment found with ID '" + id + "'. Try again.");
            } else if (found.getStatus().equals("Rented")) {
                System.out.println(found.getId() + " is already rented. Choose another item.");
            } else {
                chosen = found;
            }
        }

        int days = readDays(scanner);

        // Use the interface type to perform the rental.
        Rentable rentable = chosen;
        rentable.rent(days);

        // The fee depends on the concrete type, so it is calculated on Equipment.
        double fee = chosen.calculateFee(days);
        printSummary(chosen, days, fee);
    }

    private static Equipment findById(Equipment[] items, String id) {
        for (Equipment item : items) {
            if (item.getId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        return null;
    }

    private static int readDays(Scanner scanner) {
        while (true) {
            System.out.print("Number of days: ");
            String input = scanner.nextLine().trim();

            try {
                int days = Integer.parseInt(input);
                if (days >= 1) {
                    return days;
                }
                System.out.println("The number of days must be at least 1.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number of days.");
            }
        }
    }

    private static void printSummary(Equipment item, int days, double fee) {
        System.out.println();
        System.out.println("=== Rental Summary ===");
        System.out.println("Item:  " + item.getId() + " - " + item.getName());
        System.out.println("Days:  " + days);
        System.out.println("Total: " + String.format("%.2f", fee));
    }
}
