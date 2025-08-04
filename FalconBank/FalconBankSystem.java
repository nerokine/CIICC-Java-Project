package FalconBank;

import java.util.*;
import java.math.BigDecimal;
import java.time.*;

public class FalconBankSystem {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Map<String, User> users = new HashMap<>();
    private static final List<TransactionRecord> transactionHistory = new ArrayList<>();
    private static final List<ComplaintRecord> complaints = new ArrayList<>();
    private static final Set<String> bannedUsers = new HashSet<>();
    private static final Map<String, String> otps = new HashMap<>();

    public static void main(String[] args) {
        users.put("admin", new User("123456", new BigDecimal("10000"), "01/01/1990"));
        login();
    }

    private static void login() {
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();

        if (bannedUsers.contains(username)) {
            System.out.println("This account is banned.");
            return;
        }

        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        if (!users.containsKey(username) || !users.get(username).password.equals(password)) {
            System.out.println("Invalid username or password.");
            return;
        }

        System.out.print("Enter your birthday (MM/DD/YYYY): ");
        String birthday = scanner.nextLine();

        if (!users.get(username).birthday.equals(birthday)) {
            System.out.println("Incorrect birthday.");
            return;
        }

        generateOTP(username);
        System.out.print("Enter the OTP sent to your account: ");
        String enteredOtp = scanner.nextLine();
        if (!otps.getOrDefault(username, "").equals(enteredOtp)) {
            System.out.println("Incorrect OTP. Access denied.");
            return;
        }

        System.out.println("\nWelcome, " + username + "!");
        mainMenu(username);
    }

    private static void generateOTP(String username) {
        String otp = String.valueOf(new Random().nextInt(900000) + 100000);
        otps.put(username, otp);
        System.out.println("(Simulated) OTP for " + username + ": " + otp);
    }

    private static void mainMenu(String username) {
        while (true) {
            System.out.println("\n--- Falcon Bank Main Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");
            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    System.out.println("Your balance: PHP " + users.get(username).balance);
                    break;
                case "2":
                    System.out.println("Thank you for banking with us.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}