import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Feedback {
    private final String firstName;
    private final String lastName;
    private final String email;
    private String completeFeedback;
    private String reviewID;
    private boolean longFeedback;
    private final List<String> positiveKeywords;
    private final List<String> negativeKeywords;

    public Feedback(String firstName, String lastName, String email) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be empty!");
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be empty!");
        }
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Invalid email format! Must contain @ and .");
        }

        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        this.email = email.trim();
        this.positiveKeywords = new ArrayList<>();
        this.negativeKeywords = new ArrayList<>();
        initKeywords();
    }

    private void initKeywords() {
        positiveKeywords.addAll(List.of("satisfied", "comfortable", "impressive", "helpful", 
                "responsive", "recommend", "happy", "good", "great", "excellent", "fast"));
        negativeKeywords.addAll(List.of("dissatisfied", "uncomfortable", "poor", "bad", "slow", 
                "broken", "terrible", "expensive", "unreliable", "low"));
    }

    public List<String> extractKeywords() {
        List<String> foundKeywords = new ArrayList<>();
        if (completeFeedback == null || completeFeedback.isEmpty()) {
            return foundKeywords;
        }

        String lowerFeedback = completeFeedback.toLowerCase(Locale.ENGLISH);
        for (String keyword : positiveKeywords) {
            if (lowerFeedback.contains(keyword.toLowerCase(Locale.ENGLISH)) 
                    && !foundKeywords.contains("+ " + keyword)) {
                foundKeywords.add("+ " + keyword);
            }
        }
        for (String keyword : negativeKeywords) {
            if (lowerFeedback.contains(keyword.toLowerCase(Locale.ENGLISH)) 
                    && !foundKeywords.contains("- " + keyword)) {
                foundKeywords.add("- " + keyword);
            }
        }
        return foundKeywords;
    }

    public void analyseFeedback(boolean isConcatenation, String... sentences) {
        if (sentences == null || sentences.length == 0) {
            completeFeedback = "";
            return;
        }

        if (isConcatenation) {
            completeFeedback = feedbackUsingConcatenation(sentences);
        } else {
            completeFeedback = feedbackUsingStringBuilder(sentences).toString().trim();
        }

        checkFeedbackLength(completeFeedback);
        createReviewID();
    }

    private String feedbackUsingConcatenation(String[] sentences) {
        String concatenated = "";
        for (String s : sentences) {
            if (s != null) {
                concatenated += s + " ";
            }
        }
        return concatenated.trim();
    }

    private StringBuilder feedbackUsingStringBuilder(String[] sentences) {
        StringBuilder sb = new StringBuilder();
        for (String s : sentences) {
            if (s != null) {
                sb.append(s).append(" ");
            }
        }
        return sb;
    }

    private boolean checkFeedbackLength(String completeFeedback) {
        int length = (completeFeedback == null) ? 0 : completeFeedback.length();
        this.longFeedback = length >= 500;
        return this.longFeedback;
    }

    private void createReviewID() {
        String fullName = (firstName + lastName).trim();
        String nameSub = fullName.length() >= 6 
                ? fullName.substring(2, 6).toUpperCase(Locale.ENGLISH) 
                : (fullName + "XXXX").substring(0, 4).toUpperCase(Locale.ENGLISH);

        String feedbackTrimmed = (completeFeedback == null) ? "" : completeFeedback.trim();
        String feedbackSub = feedbackTrimmed.length() >= 15 
                ? feedbackTrimmed.substring(10, 15).toLowerCase(Locale.ENGLISH) 
                : (feedbackTrimmed + "xxxxx").substring(0, 5).toLowerCase(Locale.ENGLISH);

        int feedbackLen = (completeFeedback == null) ? 0 : completeFeedback.length();
        String lenPart = feedbackLen + "_";
        String timestamp = String.valueOf(System.currentTimeMillis()).substring(8);

        this.reviewID = String.format("%s_%s_%s%s", nameSub, feedbackSub, lenPart, timestamp);
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getCompleteFeedback() { return completeFeedback; }
    public String getReviewID() { return reviewID; }
    public boolean isLongFeedback() { return longFeedback; }
    public List<String> getPositiveKeywords() { return new ArrayList<>(positiveKeywords); } // 防御性拷贝
    public List<String> getNegativeKeywords() { return new ArrayList<>(negativeKeywords); }

    @Override
    public String toString() {
        return "=====================================\n" +
                "            Feedback Details\n" +
                "=====================================\n" +
                "First Name: " + firstName + "\n" +
                "Last Name: " + lastName + "\n" +
                "Email: " + email + "\n" +
                "Complete Feedback: " + completeFeedback + "\n" +
                "Is Long Feedback: " + (longFeedback ? "Yes" : "No") + "\n" +
                "Review ID: " + reviewID + "\n" +
                "Extracted Keywords: " + extractKeywords() + "\n" +
                "=====================================";
    }
}

//456