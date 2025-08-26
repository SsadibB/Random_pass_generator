package password.genarator;

 import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
public class PasswordGenarator {

   private static final String CHAR_LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String CHAR_UPPER = CHAR_LOWER.toUpperCase();
    private static final String NUMBER = "0123456789";
    private static final String OTHER_CHAR = "!@#$%&*()_+-=[]?";
    private static String PASSWORD_ALLOW_BASE;
    private static String PASSWORD_ALLOW_BASE_SHUFFLED;
    private static final SecureRandom random = new SecureRandom();

    static {
        PASSWORD_ALLOW_BASE = CHAR_LOWER + NUMBER + CHAR_UPPER + OTHER_CHAR;
        PASSWORD_ALLOW_BASE_SHUFFLED = shuffleString(PASSWORD_ALLOW_BASE);
    }
    public static void main(String[] args) {
        throws IOException {
        Scanner scanner = new Scanner(System.in);

        // prompt user for password length
        System.out.print("Enter password length: ");
        int length = scanner.nextInt();

        // prompt user for character type selection
        System.out.println("Select character types (comma-separated):");
        System.out.println("1 - Alphabetic (lowercase)");
        System.out.println("2 - Alphabetic (uppercase)");
        System.out.println("3 - Numeric");
        System.out.println("4 - Other (such as special characters)");
        System.out.print("Selection: ");
        String selection = scanner.next();

        // set password character set based on selection
        PASSWORD_ALLOW_BASE = "";
        if (selection.contains("1")) {
            PASSWORD_ALLOW_BASE += CHAR_LOWER;
        }
        if (selection.contains("2")) {
            PASSWORD_ALLOW_BASE += CHAR_UPPER;
        }
        if (selection.contains("3")) {
            PASSWORD_ALLOW_BASE += NUMBER;
        }
        if (selection.contains("4")) {
            PASSWORD_ALLOW_BASE += OTHER_CHAR;
        }

        if (PASSWORD_ALLOW_BASE.isEmpty()) {
            // if no character type is selected, generate password with all character types
            PASSWORD_ALLOW_BASE = CHAR_LOWER + NUMBER + CHAR_UPPER + OTHER_CHAR;
        }

        // prompt user for number of passwords to generate
        System.out.print("Enter the number of passwords to generate: ");
        int numPasswords = scanner.nextInt();

        // prompt user for file name to save passwords to
        System.out.print("Enter the file name to save the passwords to: ");
        String fileName = scanner.next();

        scanner.close();

        List<String> passwords = generateRandomPasswords(numPasswords, length);

        savePasswordsToFile(passwords, fileName);

        System.out.println("Passwords saved to " + fileName);
    }
    
}
