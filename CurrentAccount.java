
class CurrentAccount extends BankAccount {

    private static final double OVERDRAFT_LIMIT = 5000;

    CurrentAccount(String name, double initialBalance,String pin) {

        super(name, initialBalance,pin);
    }

    @Override
    public boolean withdraw(double amount) {

        if (amount <= 0) {
            return false;
        }

        if (getBalance() - amount < -OVERDRAFT_LIMIT) {

            System.out.println(
                "Overdraft limit exceeded!"
            );

            return false;
        }

        updateBalance(-amount);

        addHistory("Withdrawn: Rs. " + amount);

        return true;
    }

    @Override
    public String getAccountType() {
        return "Current Account";
    }
}
