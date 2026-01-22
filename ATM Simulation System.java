import java.util.Scanner;

class Account {
    private int pin;
    private double balance;

    public Account(int pin, double balance) {
        this.pin = pin;
        this.balance = balance;
    }

    public boolean verifyPin(int enteredPin) {
        return this.pin == enteredPin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else {
            balance -= amount;
            System.out.println("Please collect your cash.");
        }
    }
}

class ATM {
    private Account account;
    private boolean sessionActive;

    public ATM(Account account) {
        this.account = account;
        this.sessionActive = false;
    }

    public void startSession() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (account.verifyPin(enteredPin)) {
            sessionActive = true;
            System.out.println("PIN verified. Welcome!");
            showMenu(sc);
        } else {
            System.out.println("Incorrect PIN. Access denied.");
        }
    }

    private void showMenu(Scanner sc) {
        while (sessionActive) {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Balance Check");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Current Balance: ₹" + account.getBalance());
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    account.deposit(sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    account.withdraw(sc.nextDouble());
                    break;

                case 4:
                    sessionActive = false;
                    System.out.println("Thank you for using ATM. Logged out.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Account userAccount = new Account(1234, 5000.0);
        ATM atm = new ATM(userAccount);
        atm.startSession();
    }
}