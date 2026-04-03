import java.util.Scanner;

public class AdminPanel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BikeRental bikeRental = new BikeRental();
        System.out.println("=== ERyder Admin Panel ===");
        System.out.println("1. Demo the Bike Rental System");
        System.out.println("2. Exit");
        System.out.println("3. View System Logs");          
        System.out.println("4. Manage Pending Bike Requests"); 
        System.out.print("Please enter your choice (1-4): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); 

        switch (choice) {
            case 1:
                bikeRental.simulateApplicationInput();
                break;
            case 2:
                System.out.println("Exiting Admin Panel...");
                break;
            case 3:
                bikeRental.viewSystemLogs();
                break;
            case 4:
                managePendingRequests(scanner, bikeRental);
                break;
            default:
                System.out.println("Invalid choice! Exiting...");
        }

        scanner.close();
    }

    private static void managePendingRequests(Scanner scanner, BikeRental bikeRental) {
        System.out.println("\n=== Manage Pending Bike Requests ===");
        System.out.println("1. View Queue");
        System.out.println("2. Update Queue");
        System.out.println("3. Exit");
        System.out.print("Please enter your choice (1-3): ");
        int subChoice = scanner.nextInt();
        scanner.nextLine();

        switch (subChoice) {
            case 1:
                System.out.println("\n📋 Pending Bike Requests:");
                if (BikeRental.bikeRequest.isEmpty()) {
                    System.out.println("   No pending requests.");
                } else {
                    int index = 1;
                    for (BikeRequest req : BikeRental.bikeRequest) {
                        System.out.printf("   %d. %s%n", index++, req);
                    }
                }
                break;
            case 2:
                if (BikeRental.bikeRequest.isEmpty()) {
                    System.out.println("❌ Queue is empty. Nothing to update.");
                } else {
                    BikeRequest removed = BikeRental.bikeRequest.poll(); // ← Queue.poll()
                    System.out.printf("✅ Removed first request: %s%n", removed);
                }
                break;
            case 3:
                System.out.println("Returning to main menu...");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
}
