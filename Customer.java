import java.util.Scanner;

public class Customer {
    private String username;
    private int customerId;
    private String email;
    private String phoneNumber;

    public Customer(String username, int customerId, String email, String phoneNumber){
        this.username = username;
        this.customerId = customerId;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    //Getters
    public String getUsername(){
        return username;
    }
    public int getCustomerId(){
        return customerId;
    }
    public String getEmail(){
        return email;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }

    //Method to display customer
    public void displayCustomer(){    
        System.out.println("Username: " + this.username);
        System.out.println("Customer ID: " + this.customerId);
        System.out.println("Email: " + this.email);
        System.out.println("Phone: " + this.phoneNumber);
    }

    //Method to create a new customer
    public static Customer createNewCustomer(Scanner scanner){
        System.out.println("Enter details for a new customer:");
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Customer ID: ");
        int customerId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Phone Number: ");
        String phoneNumber = scanner.nextLine();

        return new Customer(username, customerId, email, phoneNumber);
    }
}
