package BankingSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService bankService = new BankService();

        while (true) {
            System.out.println("\n--- Banking System ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bankService.register();
                    break;
                case 2:
                    Account loggedInAccount = bankService.login();

                    if (loggedInAccount != null) {
                        while (true) {
                            System.out.println("\n---- Account Menu ----");
                            System.out.println("1.View Profile");
                            System.out.println("2. Deposit");
                            System.out.println("3. Withdraw");
                            System.out.println("4. Transfer");
                            System.out.println("5. View Statement");
                            System.out.println("6. Update Details");
                            System.out.println("7. Change Password");
                            System.out.println("8. Logout");

                            int option = sc.nextInt();

                            switch (option) {
                                case 1:
                                    bankService.viewProfile(loggedInAccount);
                                    break;
                                case 2:
                                    bankService.deposit(loggedInAccount);
                                    break;
                                case 3:
                                    bankService.withdraw(loggedInAccount);
                                    break;
                                case 4:
                                    bankService.transfer(loggedInAccount);
                                    break;
                                case 5:
                                    bankService.viewStatement(loggedInAccount);
                                    break;
                                case 6:
                                    bankService.updateDetails(loggedInAccount);
                                    break;
                                case 7:
                                    bankService.changePassword(loggedInAccount);
                                    break;
                                case 8:
                                    System.out.println("Logged out successfully!");
                                    break;
                                default:
                                    System.out.println("Invalid Option!");
                            }

                            if (option == 8) break;
                        }
                    }
                    break;
                case 3:
                    System.out.println("Thank you for using Banking!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}

