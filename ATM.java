import java.util.Scanner;

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: ₹" + amount);
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: ₹" + amount);
            return true;
        } else if (amount > balance) {
            System.out.println("Insufficient balance! Available: ₹" + balance);
        } else {
            System.out.println("Invalid amount!");
        }
        return false;
    }
}

public class ATM {
    private BankAccount account;
    private Scanner scanner;

    public ATM(double initialBalance) {
        this.account = new BankAccount(initialBalance);
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== Welcome to ATM ===");
        while (true) {
            showMenu();
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    withdraw();
                    break;
                case 3:
                    deposit();
                    break;
                case 4:
                    System.out.println("Thank you for using ATM. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option! Try again.");
            }
            System.out.println();
        }
    }

    private void showMenu() {
        System.out.println("\n1. Check Balance");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("4. Exit");
        System.out.print("Choose option: ");
    }

    private void checkBalance() {
        System.out.printf("Current Balance: ₹%.2f%n", account.getBalance());
    }

    private void withdraw() {
        System.out.print("Enter amount to withdraw: ₹");
        double amount = scanner.nextDouble();
        account.withdraw(amount);
    }

    private void deposit() {
        System.out.print("Enter amount to deposit: ₹");
        double amount = scanner.nextDouble();
        if (account.deposit(amount)) {
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public static void main(String[] args) {
        ATM atm = new ATM(1000.0);  // Starting balance ₹1000
        atm.start();
    }
}
