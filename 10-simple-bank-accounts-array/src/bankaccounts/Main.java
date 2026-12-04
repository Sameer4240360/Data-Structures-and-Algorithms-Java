package bankaccounts;

import java.util.Scanner;

/** Simple bank: create accounts (stored in an array), deposit, withdraw and show balance. */
public class Main {
    private static Bank[] accounts = new Bank[100];
    private static int accountCount = 0;
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Create Account\n2. Deposit\n3."
                    + " Withdraw\n4. Show Balance\n0. Exit");
            System.out.print("Choose: ");
            int choice = InputUtil.readInt(sc);
            if (choice == 0) {
                System.out.println("Program Closed.");
                break;
            }
            switch (choice) {
                case 1: createAccount(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: showBalance(); break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void createAccount() {
        if (accountCount >= accounts.length) {
            System.out.println(" Length full.");
            return;
        }
        System.out.print("Enter Account Number: ");
        String id = InputUtil.readText(sc);
        if (findAccount(id) != null) {
            System.out.println("An account with this number already exists.");
            return;
        }
        System.out.print("Enter Name: ");
        String name = InputUtil.readText(sc);

        String type;
        while (true) {
            System.out.print("Account Type (Savings/Current): ");
            type = InputUtil.readText(sc);
            if (type.equalsIgnoreCase("Savings") || type.equalsIgnoreCase("Current")) break;
            System.out.println("Please enter Savings or Current.");
        }

        System.out.print("Initial Deposit: ");
        double amt = InputUtil.readDouble(sc);
        if (amt < 0) {
            System.out.println("Initial deposit cannot be negative.");
            return;
        }

        accounts[accountCount++] = new Bank(id, name, amt, type);
        System.out.println("Account created.");
    }

    private static Bank findAccount(String id) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].accountNumber.equals(id)) {
                return accounts[i];
            }
        }
        return null;
    }

    private static void deposit() {
        System.out.print("Account Number: ");
        Bank acc = findAccount(InputUtil.readText(sc));
        if (acc != null) {
            System.out.print("Amount: ");
            double amt = InputUtil.readDouble(sc);
            if (amt <= 0) {
                System.out.println("Amount must be greater than zero.");
                return;
            }
            acc.balance += amt;
            System.out.println("Updated.");
        } else {
            System.out.println("Not found.");
        }
    }

    private static void withdraw() {
        System.out.print("Account Number: ");
        Bank acc = findAccount(InputUtil.readText(sc));
        if (acc != null) {
            System.out.print("Amount: ");
            double amt = InputUtil.readDouble(sc);
            if (amt <= 0) {
                System.out.println("Amount must be greater than zero.");
                return;
            }
            if (amt <= acc.balance) {
                acc.balance -= amt;
                System.out.println("Withdrawn.");
            } else {
                System.out.println("Insufficient funds.");
            }
        } else {
            System.out.println("Not found.");
        }
    }

    private static void showBalance() {
        System.out.print("Account Number: ");
        Bank acc = findAccount(InputUtil.readText(sc));
        if (acc != null) {
            System.out.println("Balance for " + acc.name + " (" + acc.accountType + "): " + acc.balance);
        } else {
            System.out.println("Not found.");
        }
    }
}
