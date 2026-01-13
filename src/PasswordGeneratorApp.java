import java.util.Random;
import java.util.Scanner;

public class PasswordGeneratorApp {

    // Method to generate password
    public static String generatePassword(int length) {
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String symbols = "!@#$%^&*()-_=+<>?/";

        String allChars = upper + lower + digits + symbols;
        Random rand = new Random();

        StringBuilder password = new StringBuilder();

        // Ensure password contains at least one character from each type
        password.append(upper.charAt(rand.nextInt(upper.length())));
        password.append(lower.charAt(rand.nextInt(lower.length())));
        password.append(digits.charAt(rand.nextInt(digits.length())));
        password.append(symbols.charAt(rand.nextInt(symbols.length())));

        for (int i = 4; i < length; i++) {
            password.append(allChars.charAt(rand.nextInt(allChars.length())));
        }

        return password.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("🔐 Password Generator");

        System.out.print("Enter desired password length (min 6): ");
        int length = scanner.nextInt();

        if (length < 6) {
            System.out.println("Password length should be at least 6 characters.");
        } else {
            String password = generatePassword(length);
            System.out.println("✅ Generated Password: " + password);
        }

        scanner.close();
    }
}