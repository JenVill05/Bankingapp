// CashBankingApp.java

import java.util.Scanner;

class User {
    private String username;
    private String password;
    private double balance;

    public User(String username, String password, double initialBalance) {
        this.username = username;
        this.password = password;
        this.balance = initialBalance;
    }

    public boolean authenticate(String inputUser, String inputPass) {
        return username.equals(inputUser) && password.equals(inputPass);
    }

    public double getBalance() {
        return balance;
    }

    public void transferFunds(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Transferred ₱" + amount + " successfully.");
        } else {
            System.out.println("Transfer failed: Insufficient funds or invalid amount.");
        }
    }

    public void depositFunds(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited ₱" + amount + " successfully.");
        } else {
            System.out.println("Deposit failed: Invalid amount.");
        }
    }
}

public class CashBankingApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        User user = new User("jenden", "secure123", 5000.00);

        System.out.println("Welcome to Cash Online Banking App");
        System.out.print("Enter username: ");
        String inputUser = scanner.nextLine();
        System.out.print("Enter password: ");
        String inputPass = scanner.nextLine();

        if (user.authenticate(inputUser, inputPass)) {
            System.out.println("Login successful!\n");

            boolean running = true;
            while (running) {
                System.out.println("Choose an option:");
                System.out.println("1. View Balance");
                System.out.println("2. Transfer Funds");
                System.out.println("3. Deposit Funds");
                System.out.println("4. Logout");

                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("Current Balance: ₱" + user.getBalance());
                        break;
                    case 2:
                        System.out.print("Enter amount to transfer: ₱");
                        double transferAmount = scanner.nextDouble();
                        user.transferFunds(transferAmount);
                        break;
                    case 3:
                        System.out.print("Enter amount to deposit: ₱");
                        double depositAmount = scanner.nextDouble();
                        user.depositFunds(depositAmount);
                        break;
                    case 4:
                        System.out.println("Logging out...");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Try again.");
                }

                System.out.println();
            }
        } else {
            System.out.println("Login failed: Invalid credentials.");
        }

        scanner.close();
    }
}
