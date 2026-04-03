import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class UserRegistration {
    public static final double VIP_DISCOUNT_UNDER_18_BIRTHDAY = 25.0;
    public static final double VIP_DISCOUNT_UNDER_18 = 20.0;
    public static final double VIP_BASE_FEE = 100.0;

    private String fullName;
    private String emailAddress;
    private String dateOfBirth;
    private long cardNumber;
    private String cardProvider;
    private String cardExpiryDate;
    private double feeToCharge;
    private int cvv;
    private String userType;
    private boolean emailValid;
    private boolean minorAndBirthday;
    private boolean minor;
    private boolean ageValid;
    private boolean cardNumberValid;
    private boolean cardStillValid;
    private boolean validCVV;

    public void startRegistration() {
        Scanner scanner = new Scanner(System.in);
        boolean isRegistered = false;
        while (!isRegistered) {
            try {
                registration(scanner);
                isRegistered = true;
            } catch (IllegalArgumentException e) {
                System.out.println("Registration failed: " + e.getMessage());
                System.out.println("Please try again!\n");
            }
        }
        scanner.close();
    }

    private void registration(Scanner scanner) {
        System.out.println("=== ERyder Registration ===");
        System.out.println("1. Register as a Regular User");
        System.out.println("2. Register as a VIP User");
        System.out.print("Please enter your choice (1 or 2): ");
        String choice = scanner.nextLine().trim();
        if (!choice.equals("1") && !choice.equals("2")) {
            throw new IllegalArgumentException("Invalid choice! Must be 1 or 2.");
        }
        userType = choice.equals("1") ? "Regular User" : "VIP User";

        System.out.print("Please enter your full name: ");
        fullName = scanner.nextLine().trim();
        if (fullName.isEmpty()) {
            throw new IllegalArgumentException("Full name cannot be empty!");
        }

        System.out.print("Please enter your email address: ");
        emailAddress = scanner.nextLine().trim();
        emailValid = analyseEmail(emailAddress);

        System.out.print("Please enter your date of birth (YYYY-MM-DD): ");
        dateOfBirth = scanner.nextLine().trim();
        LocalDate dob;
        try {
            dob = LocalDate.parse(dateOfBirth);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format! Must be YYYY-MM-DD.");
        }
        ageValid = analyseAge(dob);

        System.out.print("Please enter your card number: ");
        String cardNumStr = scanner.nextLine().trim();
        try {
            cardNumber = Long.parseLong(cardNumStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Card number must be numeric!");
        }
        cardNumberValid = analyseCardNumber(cardNumber);

        System.out.print("Please enter your card expiry date (MM/YY): ");
        cardExpiryDate = scanner.nextLine().trim();
        cardStillValid = analyseCardExpiryDate(cardExpiryDate);

        System.out.print("Please enter your card CVV: ");
        String cvvStr = scanner.nextLine().trim();
        try {
            cvv = Integer.parseInt(cvvStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("CVV must be numeric!");
        }
        validCVV = analyseCVV(cvv);

        finalCheckpoint();
        System.out.println("\n" + this);
    }

    private boolean analyseEmail(String email) {
    if (email == null || email.trim().isEmpty()){
        throw new IllegalArgumentException("Email cannot be empty!");
    }
    email = email.trim();
    if (email.contains("@") && email.contains(".") 
            && email.indexOf("@") < email.lastIndexOf(".")
            && !email.startsWith("@") && !email.endsWith(".")
            && !email.contains(" ")){
        System.out.println("✅ Email is valid");
        return true;
    } else {
        throw new IllegalArgumentException(
                "❌ Invalid email format! Rules:\n" +
                "  - Must contain @ and .\n" +
                "  - @ must be before .\n" +
                "  - No leading/trailing @/.\n" +
                "  - No spaces."
        );
    }
}

    private boolean analyseAge(LocalDate dob) {
        LocalDate currentDate = LocalDate.now();
        Period period = Period.between(dob, currentDate);
        int age = period.getYears();
        if (period.getMonths() < 0 || (period.getMonths() == 0 && period.getDays() < 0)) {
            age--;
        }

        boolean isBirthday = dob.getMonthValue() == currentDate.getMonthValue() 
                && dob.getDayOfMonth() == currentDate.getDayOfMonth();

        if ("VIP User".equals(userType)) {
            if (isBirthday && age > 12 && age <= 18) {
                System.out.println("Happy Birthday!\nYou get 25% discount on the VIP subscription fee for being born today and being under 18!");
                minorAndBirthday = true;
            } else if (!isBirthday && age > 12 && age <= 18) {
                System.out.println("You get 20% discount on the VIP subscription fee for being under 18!");
                minor = true;
            }
        }

        if (age < 13 || age >= 120){ 
            throw new IllegalArgumentException("Age must be between 13 and 119!");
        }
        return true;
    }

    private boolean analyseCardNumber(long cardNum) {
        String cardNumStr = String.valueOf(cardNum);
        int firstTwoDigits = cardNumStr.length() >=2 ? Integer.parseInt(cardNumStr.substring(0, 2)) : 0;
        int firstFourDigits = cardNumStr.length() >=4 ? Integer.parseInt(cardNumStr.substring(0, 4)) : 0;

        if ((cardNumStr.length() == 13 || cardNumStr.length() == 16) && cardNumStr.startsWith("4")) {
            cardProvider = "VISA";
        } else if (cardNumStr.length() == 16 
                && (firstTwoDigits >=51 && firstTwoDigits <=55 || (firstFourDigits >=2221 && firstFourDigits <=2720))) {
            cardProvider = "MasterCard";
        } else if (cardNumStr.length() == 15 
                && (cardNumStr.startsWith("34") || cardNumStr.startsWith("37"))) {
            cardProvider = "American Express";
        } else {
            throw new IllegalArgumentException("Only VISA/MasterCard/American Express accepted! (Invalid length or prefix)");
        }
        return true;
    }

    private boolean analyseCardExpiryDate(String expiryDate) {
        if (!expiryDate.matches("\\d{2}/\\d{2}")) {
            throw new IllegalArgumentException("Expiry date format must be MM/YY!");
        }
        int month = Integer.parseInt(expiryDate.substring(0, 2));
        int year = 2000 + Integer.parseInt(expiryDate.substring(3, 5));
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 01 and 12!");
        }

        LocalDate currentDate = LocalDate.now();
        int currentYear = currentDate.getYear();
        int currentMonth = currentDate.getMonthValue();

        if (year > currentYear || (year == currentYear && month >= currentMonth)) {
            System.out.println("Card is valid");
            return true;
        } else {
            throw new IllegalArgumentException("Card has expired! (Current: " + currentMonth + "/" + currentYear % 100 + ")");
        }
    }

    private boolean analyseCVV(int cvvNum) {
        String cvvStr = String.valueOf(cvvNum);
        if (("American Express".equals(cardProvider) && cvvStr.length() ==4) 
                || ("VISA".equals(cardProvider) && cvvStr.length() ==3) 
                || ("MasterCard".equals(cardProvider) && cvvStr.length() ==3)) {
            System.out.println("CVV is valid.");
            return true;
        } else {
            throw new IllegalArgumentException("Invalid CVV for " + cardProvider + "! Expected length: " 
                    + ("American Express".equals(cardProvider) ? 4 : 3) 
                    + ", Actual: " + cvvStr.length());
        }
    }

    private void finalCheckpoint() {
        if (emailValid && ageValid && cardNumberValid && cardStillValid && validCVV) {
            chargeFees();
        } else {
            throw new IllegalArgumentException("One or more fields are invalid!");
        }
    }

    private void chargeFees() {
        if (minorAndBirthday) {
            feeToCharge = VIP_BASE_FEE * (100 - VIP_DISCOUNT_UNDER_18_BIRTHDAY)/100;
        } else if (minor){
            feeToCharge = VIP_BASE_FEE * (100 - VIP_DISCOUNT_UNDER_18)/100;
        } else {
            feeToCharge = "VIP User".equals(userType) ? VIP_BASE_FEE : 0.0;
        }
        if (feeToCharge > 0) {
            String cardNumStr = String.valueOf(cardNumber);
            String lastFourDigits = cardNumStr.substring(cardNumStr.length() -4);
            System.out.printf("Fee charged: $%.2f (card ending with %s)\n", feeToCharge, lastFourDigits);
        } else {
            System.out.println("No fee for Regular User!");
        }
    }

    @Override
    public String toString() {
        String cardNumberStr = String.valueOf(cardNumber);
        String censoredPart = cardNumberStr.substring(0, cardNumberStr.length() -4).replaceAll(".", "*");
        String lastFourDigits = cardNumberStr.substring(cardNumberStr.length() -4);
        String censoredNumber = censoredPart + lastFourDigits;

        return "=== Registration Successful ===" + "\n"
                + "User Type: " + userType + "\n"
                + "Full Name: " + fullName + "\n"
                + "Email Address: " + emailAddress + "\n"
                + "Date of Birth: " + dateOfBirth + "\n"
                + "Card Number: " + censoredNumber + "\n"
                + "Card Provider: " + cardProvider + "\n"
                + "Card Expiry Date: " + cardExpiryDate + "\n"
                + "Fee Charged: $" + String.format("%.2f", feeToCharge);
    }

    public static void main(String[] args) {
        UserRegistration registration = new UserRegistration();
        registration.startRegistration();
    }
}