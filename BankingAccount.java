
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

abstract class BankAccount implements Transaction {

    private int accountNumber;
    private String accountHolder;
    private double balance;
    private String pin;

    private ArrayList<String> transactionHistory =
            new ArrayList<>();

    private static int nextAccountNumber = 1001;

    private static int totalAccounts = 0;

    protected static final double MIN_DEPOSIT = 1.0;

    BankAccount(String accountHolder, double initialBalance,String pin) {

        this.accountNumber = nextAccountNumber++;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
            this.pin = pin;

        totalAccounts++;

        addHistory("Account created with balance: Rs. " + initialBalance);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }

    @Override
    public boolean deposit(double amount) {

        if (amount < MIN_DEPOSIT) {
            return false;
        }

        balance += amount;

        addHistory("Deposited: Rs. " + amount);

        return true;
    }

    @Override
    public abstract boolean withdraw(double amount);

    protected void updateBalance(double amount) {
        balance += amount;
    }

    protected void addHistory(String message) {

        String time = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
        );

        transactionHistory.add(time + " | " + message);
    }

    public void showTransactionHistory() {

        System.out.println("\n--- TRANSACTION HISTORY ---");

        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }
    public boolean verifyPin(String enteredPin) {
    return this.pin.equals(enteredPin);
}
    public void displayDetails() {

        System.out.println("\n--- ACCOUNT DETAILS ---");

        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + getAccountType());
        System.out.printf("Balance        : Rs. %.2f%n", balance);
    }

    public abstract String getAccountType();
}
