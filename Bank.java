
import java.util.LinkedHashMap;
import java.util.Map;

class Bank {

    private Map<Integer, BankAccount> accounts =
            new LinkedHashMap<>();

    public BankAccount createSavingsAccount(
            String name, double balance,String pin) {

        if (balance < 1000) {
            System.out.println(
                "Savings account requires minimum Rs. 1000."
            );
            return null;
        }

        BankAccount account = new SavingsAccount(name, balance,pin);

        accounts.put(account.getAccountNumber(), account);

        return account;
    }

    public BankAccount createCurrentAccount(
            String name, double balance,String pin) {

        if (balance < 0) {
            System.out.println("Initial balance cannot be negative.");
            return null;
        }

        BankAccount account = new CurrentAccount(name, balance,pin);

        accounts.put(account.getAccountNumber(), account);

        return account;
    }
    public Customer authenticateCustomer(int accountNumber, String pin) {

    BankAccount account = accounts.get(accountNumber);

    if (account == null) {
        System.out.println("Account not found!");
        return null;
    }

    Customer customer = new Customer(account);

    if (customer.login(pin)) {
        return customer;
    }

    System.out.println("Invalid PIN!");
    return null;
}

    public BankAccount findAccount(int accountNumber) {

        return accounts.get(accountNumber);
    }

    public void displayAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        for (BankAccount account : accounts.values()) {

            account.displayDetails();
        }
    }

    public boolean transferMoney(
            int senderNumber,
            int receiverNumber,
            double amount) {

        if (senderNumber == receiverNumber) {
            System.out.println("Cannot transfer to the same account.");
            return false;
        }

        BankAccount sender = findAccount(senderNumber);
        BankAccount receiver = findAccount(receiverNumber);

        if (sender == null || receiver == null) {

            System.out.println("Invalid account number.");

            return false;
        }

        if (amount <= 0) {
            System.out.println("Enter a valid transfer amount.");
            return false;
        }

        if (!sender.withdraw(amount)) {

            System.out.println("Transfer failed!");

            return false;
        }

        receiver.deposit(amount);

        System.out.println("Transfer successful!");

        return true;
    }

    public void showTotalAccounts() {

        System.out.println(
            "Total Accounts: " + BankAccount.getTotalAccounts()
        );
    }
}
