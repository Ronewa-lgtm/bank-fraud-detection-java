import java.util.Scanner;

public class Main {

    private static Scanner scanner =
            new Scanner(System.in);

    private static Bank bank =
            new Bank();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n====================================");
            System.out.println("     BANK FRAUD DETECTION SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.println("====================================");

            System.out.print("Select option: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    createAccount();
                    break;

                case "2":
                    login();
                    break;

                case "3":
                    System.out.println(
                            "Thank you for using the system."
                    );

                    return;

                default:
                    System.out.println(
                            "Invalid option."
                    );
            }
        }
    }

    private static void createAccount() {

        System.out.println("\n======= CREATE ACCOUNT =======");

        System.out.print("Account Number: ");
        String accountNumber =
                scanner.nextLine();

        System.out.print("Full Name: ");
        String name =
                scanner.nextLine();

        System.out.print("Password: ");
        String password =
                scanner.nextLine();

        System.out.print("Usual Location: ");
        String location =
                scanner.nextLine();

        Account account =
                new Account(
                        accountNumber,
                        name,
                        password,
                        location
                );

        if (bank.createAccount(account)) {

            System.out.println(
                    "\nAccount created successfully!"
            );

        } else {

            System.out.println(
                    "\nAccount number already exists."
            );
        }
    }

    private static void login() {

        System.out.println("\n========== LOGIN ==========");

        System.out.print("Account Number: ");
        String accountNumber =
                scanner.nextLine();

        System.out.print("Password: ");
        String password =
                scanner.nextLine();

        Account account =
                bank.login(
                        accountNumber,
                        password
                );

        if (account == null) {

            System.out.println(
                    "\nInvalid account number or password."
            );

            return;
        }

        System.out.println(
                "\nLogin successful. Welcome "
                + account.getName() + "!"
        );

        accountMenu(account);
    }

    private static void accountMenu(
            Account account) {

        while (true) {

            System.out.println(
                    "\n================================"
            );

            System.out.println(
                    "          ACCOUNT MENU"
            );

            System.out.println(
                    "================================"
            );

            System.out.println("1. View Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. Fraud Analysis");
            System.out.println("7. Logout");

            System.out.println(
                    "================================"
            );

            System.out.print("Select option: ");

            String choice =
                    scanner.nextLine();

            switch (choice) {

                case "1":
                    account.displayAccount();
                    break;

                case "2":
                    deposit(account);
                    break;

                case "3":
                    withdraw(account);
                    break;

                case "4":
                    transfer(account);
                    break;

                case "5":
                    account.displayTransactions();
                    break;

                case "6":
                    fraudAnalysis(account);
                    break;

                case "7":

                    System.out.println(
                            "Logged out successfully."
                    );

                    return;

                default:

                    System.out.println(
                            "Invalid option."
                    );
            }
        }
    }

    private static void deposit(
            Account account) {

        try {

            System.out.print(
                    "Enter deposit amount: R"
            );

            double amount =
                    Double.parseDouble(
                            scanner.nextLine()
                    );

            account.deposit(amount);

            Transaction transaction =
                    account.getTransactions()
                            .get(account.getTransactions().size() - 1);

            FraudDetector.analyse(
                    transaction,
                    account
            );

            System.out.println(
                    "Deposit successful."
            );

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    private static void withdraw(
            Account account) {

        try {

            System.out.print(
                    "Enter withdrawal amount: R"
            );

            double amount =
                    Double.parseDouble(
                            scanner.nextLine()
                    );

            System.out.print(
                    "Enter location: "
            );

            String location =
                    scanner.nextLine();

            boolean success =
                    account.withdraw(
                            amount,
                            location
                    );

            if (!success) {

                System.out.println(
                        "Insufficient funds."
                );

                return;
            }

            Transaction transaction =
                    account.getTransactions()
                            .get(account.getTransactions().size() - 1);

            FraudDetector.analyse(
                    transaction,
                    account
            );

            transaction.displayTransaction();

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    private static void transfer(
            Account account) {

        try {

            System.out.print(
                    "Enter transfer amount: R"
            );

            double amount =
                    Double.parseDouble(
                            scanner.nextLine()
                    );

            System.out.print(
                    "Enter destination/location: "
            );

            String location =
                    scanner.nextLine();

            boolean success =
                    account.transfer(
                            amount,
                            location
                    );

            if (!success) {

                System.out.println(
                        "Insufficient funds."
                );

                return;
            }

            Transaction transaction =
                    account.getTransactions()
                            .get(account.getTransactions().size() - 1);

            FraudDetector.analyse(
                    transaction,
                    account
            );

            transaction.displayTransaction();

        } catch (NumberFormatException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    private static void fraudAnalysis(
            Account account) {

        System.out.println(
                "\n======= FRAUD ANALYSIS ======="
        );

        boolean fraudFound = false;

        for (Transaction transaction :
                account.getTransactions()) {

            FraudDetector.analyse(
                    transaction,
                    account
            );

            if (transaction.isFlagged()) {

                fraudFound = true;

                transaction.displayTransaction();
            }
        }

        if (!fraudFound) {

            System.out.println(
                    "\n✓ No suspicious transactions detected."
            );
        }

        System.out.println(
                "=============================="
        );
    }
}