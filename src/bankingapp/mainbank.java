package bankingapp;

import bankingkiskisan.banking;
import java.util.Scanner;

public class mainbank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("WELCOME TO MY SYSTEM");
        System.out.println("What do you feel like doing today?");
        System.out.println("1. Banking");
        System.out.println("2. Shopping");
        System.out.println("3. Pay Bills");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                banking[] bApp = new banking[10];
                int accountCount = 0;

                int response;
                
                do {
                    System.out.println("\n--- Banking Menu ---");
                    System.out.println("1. Register Account");
                    System.out.println("2. Sign In Account");
                    System.out.println("3. View All Accounts");
                    System.out.print("Enter Selection: ");
                    int action = sc.nextInt();

                    switch (action) {
                        case 1:
                            if (accountCount < bApp.length) {
                                bApp[accountCount] = new banking();
                                System.out.print("Enter Account No.: ");
                                bApp[accountCount].setAccountNo(sc.nextInt());
                                System.out.print("Set Account Pin: ");
                                bApp[accountCount].setPin(sc.nextInt());
                                accountCount++;
                                System.out.println("Account registered successfully!");
                            } else {
                                System.out.println("Account limit reached!");
                            }
                            break;

                        case 2:
                            int attempts = 3;
                            boolean loggedIn = false;
                            banking currentAccount = null;

                            while (attempts > 0 && !loggedIn) {
                                System.out.print("Enter Account No: ");
                                int acc = sc.nextInt();
                                System.out.print("Enter PIN: ");
                                int pn = sc.nextInt();

                                for (int i = 0; i < accountCount; i++) {
                                    if (bApp[i].verifyAccount(acc, pn)) {
                                        currentAccount = bApp[i];
                                        loggedIn = true;
                                        break;
                                    }
                                }

                                if (!loggedIn) {
                                    attempts--;
                                    if (attempts > 0) {
                                        System.out.println("LOGIN FAILED. Attempts left: " + attempts);
                                    } else {
                                        System.out.println("LOGIN FAILED. No attempts left. Returning to main menu.");
                                    }
                                }
                            }

                            if (loggedIn) {
                                System.out.println("LOGIN SUCCESS");

                                int transChoice;
                                do {
                                    System.out.println("\n--- Transactions Menu ---");
                                    System.out.println("1. Deposit");
                                    System.out.println("2. Withdraw");
                                    System.out.println("3. View Balance");
                                    System.out.println("0. Logout");
                                    System.out.print("Enter choice: ");
                                    transChoice = sc.nextInt();

                                    switch (transChoice) {
                                        case 1:
                                            System.out.print("Enter Deposit Amount: ");
                                            float depositAmount = sc.nextFloat();
                                            currentAccount.deposit(depositAmount);
                                            break;
                                        case 2:
                                            System.out.print("Enter Withdraw Amount: ");
                                            float withdrawAmount = sc.nextFloat();
                                            currentAccount.withdraw(withdrawAmount);
                                            break;
                                        case 3:
                                            currentAccount.viewBalance();
                                            break;
                                        case 0:
                                            System.out.println("Logging out...");
                                            break;
                                        default:
                                            System.out.println("Invalid choice!");
                                    }
                                } while (transChoice != 0);
                            }
                            break;

                        case 3:
                            if (accountCount == 0) {
                                System.out.println("No accounts registered yet.");
                            } else {
                                for (int i = 0; i < accountCount; i++) {
                                    System.out.println("Account " + (i + 1) + ": " + bApp[i].getAccountNo());
                                }
                            }
                            break;

                        default:
                            System.out.println("INVALID SELECTION!");
                    }

                    System.out.print("\nContinue? (1 / 0): ");
                    response = sc.nextInt();

                } while (response == 1);
                break;

            case 2:
                System.out.println("Shopping part");
                break;

            case 3:
                System.out.println("Pay Bills part");
                break;

            default:
                System.out.println("INVALID SELECTION!");
        }

        sc.close();
    }
}

