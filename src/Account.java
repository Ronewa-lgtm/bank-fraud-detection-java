import java.util.ArrayList;

public class Account {

    private String accountNumber;
    private String name;
    private String password;
    private double balance;
    private String usualLocation;

    private ArrayList<Transaction> transactions;

    public Account(String accountNumber, String name,
                   String password, String usualLocation) {

        this.accountNumber = accountNumber;
        this.name = name;
        this.password = password;
        this.usualLocation = usualLocation;
        this.balance = 0.0;

        transactions = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public double getBalance() {
        return balance;
    }

    public String getUsualLocation() {
        return usualLocation;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be greater than zero."
            );
        }

        balance += amount;

        Transaction transaction =
                new Transaction("DEPOSIT", amount, usualLocation);

        transactions.add(transaction);
    }

    public boolean withdraw(double amount, String location) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be greater than zero."
            );
        }

        if (amount > balance) {
            return false;
        }

        balance -= amount;

        Transaction transaction =
                new Transaction("WITHDRAWAL", amount, location);

        transactions.add(transaction);

        return true;
    }

    public boolean transfer(double amount, String location) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Transfer amount must be greater than zero."
            );
        }

        if (amount > balance) {
            return false;
        }

        balance -= amount;

        Transaction transaction =
                new Transaction("TRANSFER", amount, location);

        transactions.add(transaction);

        return true;
    }

    public void displayAccount() {

        System.out.println("\n========== ACCOUNT ==========");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Usual Location: " + usualLocation);
        System.out.printf("Balance: R%.2f%n", balance);
        System.out.println("==============================");
    }

    public void displayTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("\nNo transactions found.");
            return;
        }

        System.out.println("\n======= TRANSACTION HISTORY =======");

        transactions.forEach((transaction) -> {
            transaction.displayTransaction();
        });
    }

   
}