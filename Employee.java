import java.util.Scanner;

public class Employee {

    private String username;
    private String role;
    private int employeeId;
    private String department;

    //Constructor
    public Employee(String username, int employeeId, String role, String department) {
        this.username = username;
        this.employeeId = employeeId;
        this.role = role;
        this.department = department;
    }

    //Getters
    public String getUsername(){
        return username;
    }
    public String getRole(){
        return role;
    }
    public int getEmployeeId(){
        return employeeId;
    }
    public String getDepartment(){
        return department;
    }

    //Method to approve purchase
    public void approvePurchase(PurchaseApplication application){
        if(application.getStatus().equals("Pending")){
            application.setStatus("Approved");

            Furniture furnitureToSell = application.getFurniture();
            furnitureToSell.markAsSold();
        }else{
            System.out.println("Error: This application is not pending");
        }
    }

    //Create new employee method
    public static Employee createNewEmployee(Scanner scanner){
        System.out.println("Enter details for a new employee:");
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Employee ID: ");
        int employeeId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Role: ");
        String role = scanner.nextLine();

        System.out.print("Department: ");
        String department = scanner.nextLine();

        return new Employee(username, employeeId, role, department);
    }

    //Display method
    public void displayEmployee(){
        System.out.println("Username: " + username);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Role: " + role);
        System.out.println("Department: " + department);
    }
}
