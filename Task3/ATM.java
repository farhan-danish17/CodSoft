package Task3;

import java.util.Scanner;

public class ATM {
    private BankAccount account;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;
        do {
            System.out.println("\n ATM Interface ");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); 
                System.out.print("Choose an option: ");
            }
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select an option between 1 and 4.");
            }
        } while (choice != 4);
    }

    private void checkBalance() {
        System.out.printf("Your current balance is: $%.2f\n", account.getBalance());
    }

    private void deposit() {
        System.out.print("Enter amount to deposit: $");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            if (account.deposit(amount)) {
                System.out.printf("Successfully deposited $%.2f. New balance: $%.2f\n", amount, account.getBalance());
            } else {
                System.out.println("Deposit failed. Please enter a valid positive amount.");
            }
        } else {
            System.out.println("Invalid input. Please enter a valid numerical amount.");
            scanner.next(); 
        }
    }

    private void withdraw() {
        System.out.print("Enter amount to withdraw: $");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            if (account.withdraw(amount)) {
                System.out.printf("Successfully withdrew $%.2f. Remaining balance: $%.2f\n", amount, account.getBalance());
            } else {
                if (amount <= 0) {
                    System.out.println("Withdrawal failed. Please enter a valid positive amount.");
                } else {
                    System.out.println("Withdrawal failed. Insufficient funds.");
                }
            }
        } else {
            System.out.println("Invalid input. Please enter a valid numerical amount.");
            scanner.next(); 
        }
    }
}
