public class PurchaseApplication {

    private int applicationId;
    private Customer customer; 
    private Furniture furniture; 
    private String status;

    //Method to apply for purchase of furniture
    public PurchaseApplication(int applicationId, Customer customer, Furniture furniture, String status){
        this.applicationId = applicationId;
        this.customer = customer;
        this.furniture = furniture;
        this.status = "Submitted";
        furniture.setCondition("Pending Sale");
        furniture.setAvailable(false);
    }

    //Getters
    public int getApplicationId() {
        return applicationId;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public Furniture getFurniture() {
        return furniture;
    }
    
    public String getStatus() {
        return status;
    }
    
    //Setter
    public void setStatus(String newStatus) {
        this.status = newStatus;    
    }
}
