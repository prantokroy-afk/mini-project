import java.util.Scanner;

class WasteTracker {
   public String foodItem;
   public double quantityKg;
   public double costPerKg;
   public String category;
   public String date;

   public WasteTracker(String var1, double var2, double var4, String var6, String var7) {
      this.foodItem = var1;
      this.quantityKg = var2;
      this.costPerKg = var4;
      this.category = var6;
      this.date = var7;
   }java

   public double getTotalCost() {
      return this.quantityKg * this.costPerKg;
   }

   public double getCO2Impact() {
      return this.quantityKg * 2.5;
   }

   public String toString() {
      return this.foodItem + " | " + this.quantityKg + " kg | ₹" + this.getTotalCost();
   }
}

// Main class
public class Main {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      System.out.print("Enter food item: ");
      String item = sc.nextLine();

      System.out.print("Enter quantity (kg): ");
      double qty = sc.nextDouble();

      System.out.print("Enter cost per kg: ");
      double cost = sc.nextDouble();
      sc.nextLine();

      System.out.print("Enter category: ");
      String category = sc.nextLine();

      System.out.print("Enter date: ");
      String date = sc.nextLine();

      WasteTracker wt = new WasteTracker(item, qty, cost, category, date);

      System.out.println("\n--- Waste Report ---");
      System.out.println("Food Item: " + wt.foodItem);
      System.out.println("Quantity: " + wt.quantityKg + " kg");
      System.out.println("Total Cost: ₹" + wt.getTotalCost());
      System.out.println("CO2 Impact: " + wt.getCO2Impact() + " kg CO2");
      System.out.println("Category: " + wt.category);
      System.out.println("Date: " + wt.date);

      System.out.println("\nSummary: " + wt);

      sc.close();
   }
}