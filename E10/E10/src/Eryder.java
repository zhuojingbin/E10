public class Eryder {
    public static final String COMPANY_NAME = "ERyder";
    public static final double BASE_FARE = 2.0;
    public static final double PER_MINUTE_FARE = 0.15;
    public static final double PER_KM_FARE = 0.2;
    public static final int LOW_BATTERY_THRESHOLD = 20;

    private int bikeID;
    private int batteryLevel;
    private boolean isAvailable;
    private double kmDriven;
    private String linkedAccount;
    private String linkedPhoneNumber;
    private int totalUsageInMinute;
    private double totalFare;

    public Eryder(int bikeID, int batteryLevel, boolean isAvailable, double kmDriven) {
        this.bikeID = bikeID;
        setBatteryLevel(batteryLevel); 
        this.isAvailable = isAvailable;
        this.kmDriven = kmDriven;
        this.linkedAccount = "default_user";
        this.linkedPhoneNumber = "000-0000-0000";
        checkLowBattery(); 
    }

    private void checkLowBattery() {
        if (this.batteryLevel <= LOW_BATTERY_THRESHOLD) {
            System.out.printf("⚠️ Low Battery Alert (Bike ID: %d): Battery level is %d%% - Please recharge!%n",
                    bikeID, batteryLevel);
        }
    }

    public void setBatteryLevel(int batteryLevel){
        if (batteryLevel >= 0 && batteryLevel <= 100){
            this.batteryLevel = batteryLevel;
        } else {
            System.out.println("❌ Invalid battery level! Must be between 0 and 100. Setting to default (100%).");
            this.batteryLevel = 100;
        }
        checkLowBattery(); 
    }

    public void ride() {
        if (isAvailable && batteryLevel > 0) {
            System.out.printf("✅ Bike %d is available for riding.%n", bikeID);
            isAvailable = false; 
        } else if (!isAvailable) {
            System.out.printf("❌ Bike %d is already in use!%n", bikeID);
        } else {
            System.out.printf("❌ Bike %d has no battery! Cannot ride.%n", bikeID);
        }
    }

    public void returnBike(int usageMinutes, double kmRidden) {
        if (!isAvailable) {
            this.totalUsageInMinute = usageMinutes;
            this.kmDriven += kmRidden;

            this.totalFare = calculateFare(usageMinutes, kmRidden);
            
            int batteryConsumption = (int) Math.ceil(kmRidden / 2); 
            this.batteryLevel = Math.max(0, this.batteryLevel - batteryConsumption);

            this.isAvailable = true;
            
            checkLowBattery();
            
            System.out.printf("✅ Bike %d returned successfully!%n", bikeID);
            System.out.printf("   - Usage Time: %d mins | Distance: %.1f km | Fare: $%.2f%n",
                    usageMinutes, kmRidden, totalFare);
            System.out.printf("   - Remaining Battery: %d%%%n", this.batteryLevel);
        } else {
            System.out.printf("❌ Bike %d is not in use! Cannot return.%n", bikeID);
        }
    }

    public void resetBike() {
        this.batteryLevel = 100;
        this.totalUsageInMinute = 0;
        this.totalFare = 0;
        this.isAvailable = true;
        System.out.printf("🔄 Bike %d reset completed (battery full, usage/fare cleared)!%n", bikeID);
    }

    public double calculateFare(int usageMinutes, double kmRidden) {
        return BASE_FARE + (PER_MINUTE_FARE * usageMinutes) + (PER_KM_FARE * kmRidden);
    }

    public double calculateFare(int usageMinutes) {
        return BASE_FARE + (PER_MINUTE_FARE * usageMinutes);
    }

    public void printBikeDetails() {
        System.out.println("=== Bike Details ===");
        System.out.printf("Bike ID: %d%n", bikeID);
        System.out.printf("Battery Level: %d%%%n", batteryLevel);
        System.out.printf("Is Available: %s%n", isAvailable ? "Yes" : "No");
        System.out.printf("Total Distance Driven: %.1f km%n", kmDriven);
        System.out.println("------------------------------");
    }

    public void printRideDetails(int usageInMinutes) {
        this.totalUsageInMinute = usageInMinutes;
        this.totalFare = calculateFare(usageInMinutes);

        System.out.println("=== Ride Details ===");
        System.out.println("Company Name: " + COMPANY_NAME);
        System.out.println("Linked Account: " + linkedAccount);
        System.out.println("Bike ID: " + bikeID);
        System.out.println("Usage in minutes: " + totalUsageInMinute);
        System.out.printf("Total Fare: $%.2f%n", totalFare);
        System.out.println("------------------------------");
    }

    public int getBikeID() { return bikeID; }
    public void setBikeID(int bikeID) { this.bikeID = bikeID; }

    public int getBatteryLevel() { return batteryLevel; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public double getKmDriven() { return kmDriven; }
    public void setKmDriven(double kmDriven) { this.kmDriven = kmDriven; }

    public String getLinkedAccount() { return linkedAccount; }
    public void setLinkedAccount(String linkedAccount) { this.linkedAccount = linkedAccount; }

    public String getLinkedPhoneNumber() { return linkedPhoneNumber; }
    public void setLinkedPhoneNumber(String linkedPhoneNumber) { this.linkedPhoneNumber = linkedPhoneNumber; }

    public int getTotalUsageInMinute() { return totalUsageInMinute; }
    public double getTotalFare() { return totalFare; }
}

//111