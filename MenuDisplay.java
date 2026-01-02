import java.util.Scanner;

/**
 * MenuDisplay.java
 * Handles menu display and user input.
 * Follows SRP - single responsibility for UI interactions.
 * Follows OCP - can be extended for different menu types without modification.
 */
public class MenuDisplay {
    private final Scanner scanner;

    public MenuDisplay() {
        this.scanner = new Scanner(System.in);
    }

    public void showMainMenu() {
        System.out.println("\nWelcome to Stock Market Simulator!");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    public void showTradingMenu() {
        System.out.println("\nTrading Menu:");
        System.out.println("1. Buy Stock");
        System.out.println("2. Sell Stock");
        System.out.println("3. Display Portfolio");
        System.out.println("4. Display Transaction History");
        System.out.println("5. Simulate Price Changes");
        System.out.println("6. Logout");
        System.out.println("7. Add Cash Balance");
        System.out.println("8. Check Cash Balance");
        System.out.println("9. Calculate Profit/Loss");
        System.out.println("10. Show Stock Price");
        System.out.println("11. Display All Stocks");
        System.out.print("Enter your choice: ");
    }

    public int getIntInput() {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Invalid input. Please enter a number: ");
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return input;
    }

    public String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Invalid input. Please enter a number: ");
        }
        double input = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        return input;
    }

    public void closeScanner() {
        scanner.close();
    }
}
