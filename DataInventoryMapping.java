
import java.util.Scanner;

public class DataInventoryMapping {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Data Inventory & Mapping ===");

        System.out.print("Enter data type: ");
        String datatype = sc.nextLine();

        System.out.print("Enter storage location: ");
        String storageLocation = sc.nextLine();

        System.out.print("Enter sensitivity level (Low/Medium/High): ");
        String sensitivity = sc.nextLine();

        System.out.println("\n--- Data Privacy Assessment ---");
        System.out.println("Data Type       : " + datatype);
        System.out.println("Storage Location: " + storageLocation);
        System.out.println("Sensitivity     : " + sensitivity);

        System.out.println("\nAssessment completed successfully.");

        sc.close();
    }
}
