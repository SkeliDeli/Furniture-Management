import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); //Initialize scanner
        
        //Using lists to store Furniture, Employee, Customer objects
        List<Furniture> furnitureList = new ArrayList<>();
        List<Customer> customers = new ArrayList<>();
        List<Employee> employees = new ArrayList<>();

        //Used while loop to loop program
        boolean keepRunning = true; 
        while (keepRunning) { 
            displayMenu(); //Displaying main choice menu
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim(); 

            //Using switch statement to handle menu selection
            switch (choice) { 
                case "1":
                    handleCreateNewFurniture(scanner, furnitureList); //Leads to creating a new furniture piece into system
                    break;
                case "2":
                    handleCreateNewCustomer(scanner, customers); //Leads to creating new Customer into system
                    break;
                case "3":
                    handleCreateNewEmployee(scanner, employees); //Leads to creating a new employee
                    break;
                case "4":
                    handleMaintenanceRecordAddOrUpdate(scanner, furnitureList); //Leads to adding or updating a specific furniture's maintenance record
                    break;
                case "5":
                    handlePurchase(scanner, furnitureList, customers, employees); //Leads to the purchase process
                    break;
                case "6":
                    displayFurniture(furnitureList); //Displays all furniture within system
                    break;
                case "7":
                    displayCustomers(customers); //Displays all Customers within system
                    break;
                case "8":
                    displayEmployees(employees); //Displays all employees within system
                    break;
                case "9":
                    handleDisplaySpecificMaintenanceRecord(scanner, furnitureList); //Displays a specific furniture's maintenance record
                    break;
                case "10":
                    keepRunning = false; //Exits program
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from the menu.");
                    break;
            }
            System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
        }
        
        scanner.close();
    }

    //Method that displays the main menu
    private static void displayMenu() {
        System.out.println("\n Furniture Management System ");
        System.out.println("1. Add a new furniture piece");
        System.out.println("2. Add a new customer");
        System.out.println("3. Add a new employee");
        System.out.println("4. Add/Update a furniture's maintenance record");
        System.out.println("5. Purchase furniture");
        System.out.println("6. Display furniture inventory");
        System.out.println("7. Display customers");
        System.out.println("8. Display employees");
        System.out.println("9. Display specific furniture's maintenance record");
        System.out.println("10. Exit");
    }

    //Using try-catch to handle errors as they pop up to create new furniture
    private static void handleCreateNewFurniture(Scanner scanner, List<Furniture> furnitureList) {
        try { //Using try-catch to handle invalid inputs
            Furniture newFurniture = Furniture.createNewFurniture(scanner);  //Static factory method
            furnitureList.add(newFurniture);
            System.out.println("New furniture piece added to the system!");
            newFurniture.displayFurniture();
        } catch (java.util.InputMismatchException e) {  //If the user input was incorrect
            System.out.println("Invalid input. Please enter the correct data type (e.g., a number for price).");
            scanner.nextLine();
        }
    }

    //Creates new customers
    private static void handleCreateNewCustomer(Scanner scanner, List<Customer> customers) {
        try { //Using try-catch to handle invalid inputs
            Customer newCustomer = Customer.createNewCustomer(scanner);
            customers.add(newCustomer);
            System.out.println("New customer added to the system!");
            newCustomer.displayCustomer();
        } catch (java.util.InputMismatchException e) { //If the data input was incorrect
            System.out.println("Invalid input. Please enter the correct data type.");
            scanner.nextLine();
        }
    }

    //Creates new employees
    private static void handleCreateNewEmployee(Scanner scanner, List<Employee> employees) {
        try { //Using try-catch to handle invalid inputs
            Employee newEmployee = Employee.createNewEmployee(scanner);
            employees.add(newEmployee);
            System.out.println("New employee added to the system!");
            newEmployee.displayEmployee();
        } catch (java.util.InputMismatchException e) { //If the data input was incorrect
            System.out.println("Invalid input. Please enter the correct data type.");
            scanner.nextLine();
        }
    }

    //Creates new maintenance record or updates existing ones
    private static void handleMaintenanceRecordAddOrUpdate(Scanner scanner, List<Furniture> furnitureList) {
        if (furnitureList.isEmpty()) { //Checking if there are any furniture pieces
            System.out.println("No furniture available. Add furniture first.");
            return;
        }

        //Prompting whether they want to add or update a furniture piece
        System.out.println("Do you want to add or update a maintenance record? (add/update/skip)");
        String action = scanner.nextLine().trim().toLowerCase();
        if (action.equals("add") || action.equals("update")) { //Using logical OR to store correct input
            System.out.println(" Maintenance Record " + (action.equals("add") ? "Addition" : "Update"));

            int furnitureIdToUpdate = -1; //Setting initial data to be invalid (Has to be verified later)
            System.out.print("Enter the ID of the furniture piece: ");
            try { //Using try-catch to handle invalid inputs
                furnitureIdToUpdate = scanner.nextInt();
                scanner.nextLine();
            } catch (java.util.InputMismatchException e) { //If the furniture ID input was invalid
                System.out.println("Invalid input. Please enter a valid furniture ID.");
                scanner.nextLine();
            }

            //Going through the entire furniture list to find the specific furniture ID
            Furniture furnitureToUpdate = null;
            for (Furniture furniture : furnitureList) {
                if (furniture.getFurnitureId() == furnitureIdToUpdate) {
                    furnitureToUpdate = furniture;
                    break; //Exits the loop once the furniture is found
                }
            }

            if (furnitureToUpdate != null) { 
                System.out.println((action.equals("add") ? "Adding" : "Updating") + " the maintenance record for " + furnitureToUpdate.getName() + ".");
                
                //Prompt for new maintenance data
                System.out.print("Date of maintenance (e.g., YYYY-MM-DD): ");
                String date = scanner.nextLine();

                System.out.print("Issue description: ");
                String issue = scanner.nextLine();

                System.out.print("Repair performed: ");
                String repair = scanner.nextLine();

                System.out.print("Technician Name: ");
                String technicianName = scanner.nextLine();

                furnitureToUpdate.updateMaintenanceRecord(date, issue, repair, technicianName);
                System.out.println("\nMaintenance record " + (action.equals("add") ? "added" : "updated") + " successfully!");
                furnitureToUpdate.displayMaintenanceRecord();
            } else {
                System.out.println("No furniture found with ID: " + furnitureIdToUpdate); //If there is no matching furniture id, return with an error
            }
        }
    }

    //Gives an opportunity to purchase furniture
    private static void handlePurchase(Scanner scanner, List<Furniture> furnitureList, List<Customer> customers, List<Employee> employees) {
        //Checking if there are furniture pieces, customers, and employees to handle purchase process
        if (furnitureList.isEmpty()) {
            System.out.println("No furniture available. Add furniture first.");
            return;
        }
        if (customers.isEmpty()) {
            System.out.println("No customers available. Add a customer first.");
            return;
        }
        if (employees.isEmpty()) {
            System.out.println("No employees available. Add an employee first.");
            return;
        }

        System.out.println("~~~ Purchase Application ~~~");
        
        //Getting the person purchasing ID
        int customerId = -1;
        System.out.print("Enter customer's ID: ");
        try { //Using try-catch to handle invalid inputs
            customerId = scanner.nextInt();
            scanner.nextLine();
        } catch (java.util.InputMismatchException e) {  //If the customer id input was invalid
            System.out.println("Invalid input. Please enter a valid customer ID.");
            scanner.nextLine();
        }

        Customer customer = null;
        for (Customer c : customers) { //Going through customers within system to find the inputted customer
            if (c.getCustomerId() == customerId) {
                customer = c;
                break;
            }
        }

        if (customer == null) { //If the customer id was not found through for loop
            System.out.println("No customer found with ID: " + customerId);
            return;
        }

        //Getting the furniture ID that the customer wants
        int furnitureId = -1;
        System.out.print("Enter Furniture ID to purchase: ");
        try { //Using try-catch to handle invalid inputs
            furnitureId = scanner.nextInt();
            scanner.nextLine();
        } catch (java.util.InputMismatchException e) { //If furniture id input was invalid
            System.out.println("Invalid input. Please enter a valid furniture ID.");
            scanner.nextLine();
        }

        Furniture furnitureToPurchase = null;
        for (Furniture f : furnitureList) { //Going through furniture within system to find the inputted furniture
            if (f.getFurnitureId() == furnitureId) {
                furnitureToPurchase = f;
                break;
            }
        }

        if (furnitureToPurchase == null) { //If no furniture was found with the ID
            System.out.println("No furniture found with ID: " + furnitureId);
            return;
        }
        if (!furnitureToPurchase.getIsAvailable()) { //If the furniture is not available for purchase
            System.out.println("Furniture is not available for purchase.");
            return;
        }

        //Creating an application and setting it 
        int applicationId = 1; 
        PurchaseApplication application = new PurchaseApplication(applicationId, customer, furnitureToPurchase, "Submitted");
        application.setStatus("Pending");
        System.out.println("Purchase application submitted and set to Pending.");
        
        //Getting employee ID
        System.out.print("Enter Employee ID to review: ");
        int employeeId = -1; //Setting id to invalid (should not be valid until the input later is valid)
        try { //Using try-catch to handle invalid inputs
            employeeId = scanner.nextInt();
            scanner.nextLine();
        } catch (java.util.InputMismatchException e) { //If input is invalid
            System.out.println("Invalid input. Please enter a valid employee ID.");
            scanner.nextLine();
        }

        Employee reviewer = null;
        for (Employee e : employees) { //Going through employee list within system to find inputted employee ID
            if (e.getEmployeeId() == employeeId) {
                reviewer = e;
                break;
            }
        }

        if (reviewer == null) { //If no employee with the ID was found through the for loop
            System.out.println("No employee found with ID: " + employeeId);
            return;
        }

        //Prompting program user with how the employee reviews the application
        System.out.print("Should employee approve the purchase? (yes/no): ");
        String approve = scanner.nextLine().trim().toLowerCase();
        if (approve.equals("yes")) { //If the employee approves the purchase
            reviewer.approvePurchase(application);
        } else { //Rejects application if employee doesn't approve
            application.setStatus("Rejected");
            System.out.println("Purchase application rejected by employee.");
        }
        
        //Displaying outcome of the purchase depending on if the process was approved
        System.out.println("\n~~~ Purchase Outcome ~~~");
        System.out.println("Application Status: " + application.getStatus());
        System.out.println("Furniture Condition: " + furnitureToPurchase.getCondition());
        System.out.println("Furniture Availability: " + (furnitureToPurchase.getIsAvailable() ? "Available" : "Not Available"));
    }

    //Used to display all furniture within system
    private static void displayFurniture(List<Furniture> furnitureList) {
        if (furnitureList.isEmpty()) { //Checking if the system has any stored furniture
            System.out.println("No furniture to display.");
            return;
        }
        System.out.println("\n~~~ Furniture Inventory ~~~"); //displays all furniture
        for (Furniture furniture : furnitureList) {
            furniture.displayFurniture();
            System.out.println();
        }
    }

    //Used to display all customers within system
    private static void displayCustomers(List<Customer> customers) {
        if (customers.isEmpty()) { //Checking if the system has any stored customers
            System.out.println("No customers to display.");
            return;
        }
        System.out.println("\n~~~ Customers ~~~"); //Displays all customers
        for (Customer customer : customers) {
            customer.displayCustomer();
            System.out.println();
        }
    }

    //Used to display all employees within system
    private static void displayEmployees(List<Employee> employees) {
        if (employees.isEmpty()) { //Checking if the system has any stored employees
            System.out.println("No employees to display.");
            return;
        }
        System.out.println("\n~~~ Employees ~~~"); //Displays all employees
        for (Employee e : employees) {
            e.displayEmployee();
            System.out.println();
        }
    }

    //Used to display a furniture's maintenance record
    private static void handleDisplaySpecificMaintenanceRecord(Scanner scanner, List<Furniture> furnitureList) {
        if (furnitureList.isEmpty()) { //Checking if there are furniture pieces in system
            System.out.println("No furniture available. Add furniture first.");
            return;
        }

        System.out.println("\n~~~ Display Specific Furniture's Maintenance Record ~~~");
        
        // Display available furniture for reference
        System.out.println("Available furniture:"); //Shows all furniture within system
        for (Furniture furniture : furnitureList) {
            System.out.println("ID: " + furniture.getFurnitureId() + " - " + furniture.getName() + " (" + furniture.getCategory() + ")");
        }
        
        //Prompt asking which furniture's maintenance record is to be seen
        System.out.print("Enter the ID of the furniture whose maintenance record you want to view: ");
        int furnitureId = -1;
        try {
            furnitureId = scanner.nextInt();
            scanner.nextLine();
        } catch (java.util.InputMismatchException e) { 
            System.out.println("Invalid input. Please enter a valid furniture ID.");
            scanner.nextLine();
            return;
        }

        Furniture targetFurniture = null;
        for (Furniture furniture : furnitureList) { //Going through furniture within system to find the inputted furniture id
            if (furniture.getFurnitureId() == furnitureId) {
                targetFurniture = furniture;
                break;
            }
        }

        if (targetFurniture != null) { //If furniture was found, display its maintenance record
            System.out.println("\n~~~ Maintenance Record for " + targetFurniture.getName() + " ~~~");
            targetFurniture.displayMaintenanceRecord();
        } else { //If the furniture ID could not be found, then return with no furniture found
            System.out.println("No furniture found with ID: " + furnitureId);
        }
    }
}
