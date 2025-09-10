public class MaintenanceRecord {
    
    private int furnitureId;
    private String lastMaintenanceDate;
    private String issue;
    private String repair;
    private String technician;

    //Constructor
    public MaintenanceRecord(int furnitureId, String lastMaintenanceDate, String issue, String repair, String technician){
        this.furnitureId = furnitureId;
        this.lastMaintenanceDate = lastMaintenanceDate;
        this.issue = issue;
        this.repair = repair;
        this.technician = technician;
    }
     
    //Updating maintenance record method
    public void updateMaintenanceRecord(String date, String issue, String repair, String technicianName){
        this.lastMaintenanceDate = date;
        this.issue = issue;
        this.repair = repair;
        this.technician = technicianName;
    }

    //Display maintenance record
    public void displayMaintenanceRecord(){
        System.out.println("Furniture ID: " + furnitureId);
        System.out.println("Last maintenance date: " + lastMaintenanceDate);
        System.out.println("Issue: " + issue);
        System.out.println("Repair: " + repair);
        System.out.println("Technician: " + technician);
    }
}
