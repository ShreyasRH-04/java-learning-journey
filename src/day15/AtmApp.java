package day15;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class AtmApp {
    static double balance = 10000;
    static String pin = "1234";
    static double dailyWithdrawn = 0;
    static final double DAILY_LIMIT = 20000;
    static Scanner sc = new Scanner(System.in);

    static String[] history = new String[5];
    static int historyCount = 0;

    static boolean login() {
        int attempt = 3;
        String UserPin;

        while(attempt>0) {
                System.out.print("Enter PIN: ");
                UserPin = sc.next();

                 if (!UserPin.matches("\\d{4}")) {
                     System.out.println("PIN must contain exactly 4 digits.");
                     attempt--;
                     System.out.println(attempt + " attempts remaining");
                     continue;
                 }

                if(UserPin.equals(pin)) {
                    return true;
                }
                System.out.println("Incorrect pin");
                attempt--;
                System.out.println(attempt+" attempt remaining");
        }
        return false;
    }

    static void checkBalance(){
        System.out.printf("Balance: %.2f%n", balance);
    }

    static void deposit() {
        double amount;
        while(true) {
            try {
                System.out.print("Enter the amount to deposit: ");
                amount = sc.nextDouble();
                if (!Double.isFinite(amount) || amount <= 0) {   // check and reject Nan and Infinity
                    System.out.println("Enter valid amount");
                    continue;
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("Error: enter valid amount!");
                sc.nextLine();  // clears invalid i/p from scanner buffer
                continue;
            }
        }
        balance += amount;
        saveBalance();  // Save updated balance
        System.out.println("Deposit successful!");
        System.out.printf("Updated balance: %.2f%n", balance);
        addHistory(String.format("Deposit: ₹%.2f", amount));
    }

    static void showMenu() {
        System.out.println("\n===== ATM MENU =====");
        System.out.println("1. Check balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Mini Statement");
        System.out.println("5. Change PIN");
        System.out.println("6. Exit");
        System.out.print("Choose: ");
    }

    static void withdraw() {
        double amount;
        while(true) {
            try {
                System.out.print("Enter the amount to withdraw: ");
                amount = sc.nextDouble();
                if (!Double.isFinite(amount) || amount <= 0) {      // check and reject NaN  and Infinity and <=0
                    System.out.println("Enter valid amount");
                    continue;
                }
                if(amount > balance) {
                    System.out.println("Insufficient balance");
                    continue;
                }
                if (dailyWithdrawn + amount > DAILY_LIMIT) {
                    System.out.println("Daily withdrawal limit exceeded!");
                    System.out.printf("Remaining daily limit: ₹%.2f%n",
                            DAILY_LIMIT - dailyWithdrawn);
                    continue;
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("Error: enter valid amount!");
                sc.nextLine();   // clears invalid i/p from scanner buffer
                continue;
            }
        }
        balance -= amount;
        dailyWithdrawn += amount;
        saveBalance();  // Save updated balance
        System.out.println("Withdraw successful!");
        System.out.printf("Remaining balance: %.2f%n", balance);
        addHistory(String.format("Withdrawal: ₹%.2f", amount));
        System.out.printf("Remaining daily limit: ₹%.2f%n", DAILY_LIMIT - dailyWithdrawn);
        saveBalance();
    }

    static void addHistory(String entry){
        if(historyCount < history.length) {
            history[historyCount] = entry;
            historyCount++;
        } else {
            int i;
            for (i = 1; i <= history.length - 1; i++) {
                history[i - 1] = history[i];
            }
            history[history.length - 1] = entry;
        }
    }

    static void showStatement() {
        if(historyCount == 0) {
            System.out.println("No transactions found");
            return;
        }
        System.out.println("Transaction history: ");
        for(int i=0; i<historyCount; i++) {
            System.out.println((i + 1) + ". " + history[i]);
        }
    }

    static void changePin(){
                System.out.print("Enter your current pin");
                String currentPin = sc.next();

                if(!(currentPin.equals(pin))) {
                    System.out.println("Incorrect PIN");
                    return;
                }
                while(true) {
                    System.out.print("Enter new pin: ");
                    String newPin = sc.next();

                    if (!newPin.matches("\\d{4}")) {
                        System.out.println("PIN must be exactly 4 digit");
                        continue;
                    }

                    pin = newPin;
                    System.out.println("PIN changed successfully!");
                    break;
                }
    }

    static void loadBalance() {
        try(BufferedReader br = new BufferedReader(new FileReader("balance.txt"))) {
              String data = br.readLine();

            if(data != null) {
                double savedBalance = Double.parseDouble(data);

                if (Double.isFinite(savedBalance) && savedBalance >= 0) {
                    balance = savedBalance;
                } else {
                    System.out.println("Invalid balance. Using default.");
                }
            } else {
                System.out.println("File is empty. Using default balance.");
            }
        } catch(IOException | NumberFormatException e) {
            System.out.println("Unable to load balance. Using default balance.");        }
    }

    static void saveBalance() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("balance.txt"))) {
            bw.write(String.valueOf(balance));
        } catch (IOException e) {
            System.out.println("Error saving balance: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        loadBalance();
        if(!login()) {
            System.out.println("Too many wrong attempts. Card locked.");
            return;
        }

        int choice = 0;
        do {
            showMenu();
            try {
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error: enter valid input");
                sc.nextLine();     // clears invalid i/p from scanner buffer
                choice = 0;
                continue;
            }
            switch(choice) {
                case 1: checkBalance(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: showStatement(); break;
                case 5: changePin(); break;
                case 6: saveBalance(); System.out.println("Thank you. Goodbye!"); break;
                default: System.out.println("Invalid!");
            }
        } while(choice != 6);

        sc.close();
    }
}