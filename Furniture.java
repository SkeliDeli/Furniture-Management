import java.util.Scanner;

public class Furniture {
    
    private String name;
    private String category;
    private String condition;
    private int furnitureId;
    private double price;
    private boolean isAvailable;
    private MaintenanceRecord maintenanceRecord;

    //Constructor
    public Furniture (int furnitureId, String name, String category, String condition, double price, boolean isAvailable){
        this.furnitureId = furnitureId;
        this.name = name;
        this.category = category;
        this.condition = condition;
        this.price = price;
        this.isAvailable = isAvailable;
        this.maintenanceRecord = new MaintenanceRecord(furnitureId, "N/A", "N/A", "N/A", "N/A");
    }

    //Getters
    public String getName(){
        return name;
    }
    public String getCategory(){
        return category;
    }
    public String getCondition(){
        return condition;
    }
    public int getFurnitureId(){
        return furnitureId;
    }
    public double getPrice(){
        return price;
    }
    public boolean getIsAvailable(){
        return isAvailable;
    }

    //Setters
    public void setCondition(String condition) {
        this.condition = condition;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    //Mark as sold method
    public void markAsSold(){
        this.condition = "Sold";
        this.isAvailable = false;
    }

    //Displaying furniture information
    public void displayFurniture(){
        System.out.println("Name: " + this.name);
        System.out.println("Category: " + this.category);
        System.out.println("Condition: " + this.condition);
        System.out.println("Price: $" + String.format("%.2f", this.price));
        System.out.println("Available: " + (this.isAvailable ? "Yes" : "No"));
    }

    //Displaying maintenance record
    public void displayMaintenanceRecord() {
        this.maintenanceRecord.displayMaintenanceRecord();
    }

    //Updating maintenance record
    public void updateMaintenanceRecord(String date, String issue, String repair, String technician) {
        this.maintenanceRecord.updateMaintenanceRecord(date, issue, repair, technician);
    }

    //Creating new furniture    
    public static Furniture createNewFurniture(Scanner scanner) {      
        System.out.println("Enter details for a new furniture piece:");
        System.out.print("Furniture ID: ");
        int furnitureId = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Furniture Name: ");
        String furnitureName = scanner.nextLine();

        System.out.print("Category (e.g., Chair, Table, Sofa, Bed): ");
        String furnitureCategory = scanner.nextLine();

        System.out.print("Condition (New, Used, Refurbished): ");
        String furnitureCondition = scanner.nextLine();

        System.out.print("Price: $");
        double furniturePrice = scanner.nextDouble();
        scanner.nextLine();

        return new Furniture(furnitureId, furnitureName, furnitureCategory, furnitureCondition, furniturePrice, true);
    }      
}
