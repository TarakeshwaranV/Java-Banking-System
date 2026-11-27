
class SavingsAccount extends BankAccount {

    private static final double MINIMUM_BALANCE = 1000;

    SavingsAccount(String name, double initialBalance,String pin) {

        super(name, initialBalance,pin);
    }

    @Override
    public boolean withdraw(double amount) {

        if (amount <= 0) {
            return false;
        }

        if (getBalance() - amount < MINIMUM_BALANCE) {

            System.out.println(
                "Insufficient balance! Minimum balance of Rs. 1000 must be maintained."
            );

            return false;
        }

        updateBalance(-amount);

        addHistory("Withdrawn: Rs. " + amount);

        return true;
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }
}
