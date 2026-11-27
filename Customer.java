
public class Customer {

    private BankAccount account;

    public Customer(BankAccount account) {
        this.account = account;
    }

    public boolean login(String enteredPin) {
        return account.verifyPin(enteredPin);
    }

    public void checkBalance() {
        System.out.println("Balance: " + account.getBalance());
    }

    public boolean withdraw(double amount) {
        return account.withdraw(amount);
    }

    public boolean deposit(double amount) {
        return account.deposit(amount);
    }
}
