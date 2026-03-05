package BankingSystem;


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

    public class BankService {
        private Map<Integer, Account> accounts = new HashMap<>();
        private int accountCounter = 1001;
        private Scanner sc = new Scanner(System.in);

        public void register() {
            System.out.println("Enter Name:");
            String name = sc.nextLine();

            System.out.println("Enter Address:");
            String address = sc.nextLine();

            System.out.println("Enter Phone:");
            String phone = sc.nextLine();

            System.out.println("Enter Password:");
            String password = sc.nextLine();

            System.out.println("Enter Initial Deposit:");
            double deposit = 0;

            if (sc.hasNextDouble()) {
                deposit = sc.nextDouble();
                sc.nextLine();
            } else {
                System.out.println("Invalid deposit amount!");
                sc.next();
                return;
            }

            User user = new User(name, address, phone, password);
            Account account = new Account(accountCounter, user, deposit);
            account.addTransaction("Initial Deposit", deposit);
            accounts.put(accountCounter, account);

            System.out.println("Registration Successful!");
            System.out.println("Your Account Number: " + accountCounter);

            accountCounter++;
        }

        public Account login() {

            System.out.println("Enter Account Number:");
            int accNo = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Password:");
            String password = sc.nextLine();

            Account account = accounts.get(accNo);

            if (account != null && account.getUser().getPassword().equals(password)) {
                System.out.println("Login Successful!");
                System.out.println("Welcome " + account.getUser().getName());
                return account;
            } else {
                System.out.println("Invalid Account Number or Password!");
                return null;
            }
        }


        public void deposit(Account account) {
            System.out.println("Enter amount to deposit:");
            if (sc.hasNextDouble()) {
                double amount = sc.nextDouble();


                if (amount <= 0) {
                    System.out.println("Invalid amount!");
                    return;
                }

                account.deposit(amount);
                System.out.println("Deposit Successful!");
                System.out.println("Current Balance: " + account.getBalance());
            } else {
                System.out.println("Please enter a valid numeric amount!");
                sc.next();
            }
        }

        public void withdraw(Account account) {
            System.out.println("Enter amount to withdraw:");
            if (sc.hasNextDouble()) {
                double amount = sc.nextDouble();

                try {
                    account.withdraw(amount);
                    System.out.println("Withdrawal Successful!");
                    System.out.println("Current Balance: " + account.getBalance());
                } catch (InsufficientFundsException e) {
                    System.out.println(e.getMessage());
                }
            } else {
                System.out.println("Please enter a valid numeric amount!");
                sc.next();
            }
        }

        public void transfer(Account sender) {

            System.out.println("Enter Receiver Account Number:");
            int receiverAccNo = sc.nextInt();

            Account receiver = accounts.get(receiverAccNo);

            if (receiver == null) {
                System.out.println("Receiver account not found!");
                return;
            }

            System.out.println("Enter amount to transfer:");

            if (sc.hasNextDouble()) {
                double amount = sc.nextDouble();

                if (amount <= 0) {
                    System.out.println("Invalid amount!");
                    return;
                }

                try {
                    sender.deductBalanceOnly(amount);
                    sender.addTransaction("Transfer Sent", amount);

                    receiver.addBalanceOnly(amount);
                    receiver.addTransaction("Transfer Received", amount);

                    System.out.println("Transfer Successful!");

                    System.out.println("Transferred Amount: " + amount);
                    System.out.println("Your Updated Balance: " + sender.getBalance());

                } catch (InsufficientFundsException e) {
                    System.out.println(e.getMessage());
                }

            } else {
                System.out.println("Invalid amount!");
                sc.next();
            }
        }

        public void viewStatement(Account account) {
            System.out.println("---- Transaction History ----");

            if (account.getTransactions().isEmpty()) {
                System.out.println("No transactions found.");
                return;
            }

            for (Transaction t : account.getTransactions()) {
                System.out.println(t);
            }
        }
        public void updateDetails(Account account) {

            User user = account.getUser();

            System.out.println("---- Current Details ----");
            System.out.println("Name: " + user.getName());
            System.out.println("Address: " + user.getAddress());
            System.out.println("Phone: " + user.getPhone());

            sc.nextLine();

            System.out.println("Enter New Name:");
            String name = sc.nextLine();

            System.out.println("Enter New Address:");
            String address = sc.nextLine();

            System.out.println("Enter New Phone:");
            String phone = sc.nextLine();

            user.updateDetails(name, address, phone);

            System.out.println("Account Updated Successfully!");
        }
        public void changePassword(Account account) {

            sc.nextLine(); // clear buffer

            System.out.println("Enter Current Password:");
            String current = sc.nextLine();

            if (!account.getUser().getPassword().equals(current)) {
                System.out.println("Incorrect Current Password!");
                return;
            }

            System.out.println("Enter New Password:");
            String newPass = sc.nextLine();

            account.getUser().changePassword(newPass);

            System.out.println("Password Changed Successfully!");
        }
        public void viewProfile(Account account) {

            System.out.println("\n---- Account Details ----");

            System.out.println("Account Number: " + account.getAccountNumber());
            System.out.println("Name: " + account.getUser().getName());
            System.out.println("Address: " + account.getUser().getAddress());
            System.out.println("Phone: " + account.getUser().getPhone());
            System.out.println("Current Balance: " + account.getBalance());

        }
    }

