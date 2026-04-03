public class Main {
    public static void main(String[] args){
        System.out.println("=== ERyder Bike Test ===");
        Eryder defaultBike = new Eryder(101, 75, true, 45.5);
        defaultBike.printBikeDetails();

        Eryder paramBike = new Eryder(101, 75, true, 45.5);
        paramBike.ride();
        paramBike.printBikeDetails();

        Eryder testBike = new Eryder(102, 110, false, 10.0); // 无效电池（自动修正为100）
        testBike.printBikeDetails();

        System.out.println("\n=== Feedback Test ===");
        String[] feedbackSentences = {
                "I was very satisfied with the service.",
                "The e-Bike is quite comfortable to ride.",
                "The battery life of the e-Bike is impressive.",
                "The customer support was helpful and responsive.",
                "I would recommend this e-Bike to my friends and family."
        };
        Feedback userFeedback = new Feedback("Alice", "Smith", "alice.smith@example.com");
        userFeedback.analyseFeedback(false, feedbackSentences);
        System.out.println(userFeedback);

        System.out.println("\n=== Rental System Test ===");
        AdminPanel.main(null);
    }
}
//ciallo~