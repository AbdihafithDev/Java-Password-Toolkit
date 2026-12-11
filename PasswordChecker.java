
public class PasswordChecker {

    public void checkPassword(String password) {

        int score = 0;

        boolean hasLowercase = password.matches(".*[a-z].*");
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasNumber = password.matches(".*[0-9].*");
        boolean hasSymbol = password.matches(".*[^a-zA-Z0-9].*");

        boolean longEnough = password.length() >= 8;
        boolean veryLong = password.length() >= 12;

        if (longEnough) score++;
        if (veryLong) score++;
        if (hasLowercase) score++;
        if (hasUppercase) score++;
        if (hasNumber) score++;
        if (hasSymbol) score++;

        System.out.println("\n========== PASSWORD REPORT ==========");

        System.out.println("Password length: " + password.length());
        System.out.println("Lowercase letters: " + hasLowercase);
        System.out.println("Uppercase letters: " + hasUppercase);
        System.out.println("Numbers: " + hasNumber);
        System.out.println("Special symbols: " + hasSymbol);
        System.out.println("Strength score: " + score + "/6");

        if (score <= 2) {
            System.out.println("Strength: WEAK");
            System.out.println("Recommendation: Increase length and variety.");
        } else if (score <= 4) {
            System.out.println("Strength: MEDIUM");
            System.out.println("Recommendation: Improve length and variety.");
        } else {
            System.out.println("Strength: STRONG");
            System.out.println("Recommendation: Good character variety and length.");
        }

        System.out.println("=====================================");
    }
}

