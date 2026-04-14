import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class wastetrackermain {

    static List<WasteTracker> wasteList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║      FOOD WASTE TRACKER          ║");
        System.out.println("╚══════════════════════════════════╝");

        int choice;
        do {
            printMenu();
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addEntry();
                    break;
                case 2:
                    viewAllEntries();
                    break;
                case 0:
                    System.out.println("\nExiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    static void printMenu() {
        System.out.println("\n----------------------------------");
        System.out.println("  1. Add Waste Entry");
        System.out.println("  2. View All Entries");
        System.out.println("  0. Exit");
        System.out.println("----------------------------------");
    }

    static void addEntry() {
        System.out.println("\n--- ADD WASTE ENTRY ---");

        System.out.print("Food Item     : ");
        String foodItem = sc.nextLine();

        System.out.print("Quantity (kg) : ");
        double quantity = sc.nextDouble();

        System.out.print("Cost per kg (Rs): ");
        double costPerKg = sc.nextDouble();
        sc.nextLine(); // consume newline

        System.out.print("Category      : ");
        String category = sc.nextLine();

        System.out.print("Date (DD-MM-YYYY): ");
        String date = sc.nextLine();

        WasteTracker entry = new WasteTracker(foodItem, quantity, costPerKg, category, date);
        wasteList.add(entry);

        System.out.println("\nEntry added successfully!");
        System.out.println("   " + entry);
    }

    static void viewAllEntries() {
        System.out.println("\n--- ALL WASTE ENTRIES ---");

        if (wasteList.isEmpty()) {
            System.out.println("No entries found. Add some first!");
            return;
        }

        System.out.printf("%-5s %-12s %-15s %-8s %-12s %-12s %-10s%n",
                "No.", "Date", "Food Item", "Qty(kg)", "Cost/kg", "Total", "CO2(kg)");
        System.out.println("------------------------------------------------------------------");

        for (int i = 0; i < wasteList.size(); i++) {
            WasteTracker w = wasteList.get(i);
            System.out.printf("%-5d %-12s %-15s %-8.2f %-12.2f %-12.2f %-10.2f%n",
                    i + 1,
                    w.getDate(),
                    w.getFoodItem(),
                    w.getQuantityKg(),
                    w.getCostPerKg(),
                    w.getTotalCost(),
                    w.getCO2Impact());
        }

        System.out.println("------------------------------------------------------------------");
        System.out.printf("Total entries: %d%n", wasteList.size());
    }
}