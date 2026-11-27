
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static Bank bank = new Bank();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       JAVA BANKING SYSTEM");
            System.out.println("================================");

            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Transfer Money");
            System.out.println("7. Display Account Details");
            System.out.println("8. Display All Accounts");
            System.out.println("9. Transaction History");
            System.out.println("10. Total Accounts");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    createSavings();
                    break;

                case 2:
                    createCurrent();
                    break;

                case 3:
                    depositMoney();
                    break;

                case 4:
                    withdrawMoney();
                    break;

                case 5:
                    checkBalance();
                    break;

                case 6:
                    transferMoney();
                    break;

                case 7:
                    displayAccount();
                    break;

                case 8:
                    bank.displayAllAccounts();
                    break;

                case 9:
                    transactionHistory();
                    break;

                case 10:
                    bank.showTotalAccounts();
                    break;

                case 0:
                    System.out.println("Thank you for using our bank!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }

    static void createSavings() {

        sc.nextLine();

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        BankAccount account =
                bank.createSavingsAccount(name, balance);

        if (account != null) {

            System.out.println("Savings account created successfully!");

            System.out.println(
                "Your Account Number: " + account.getAccountNumber()
            );
        }
    }

    static void createCurrent() {

        sc.nextLine();

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        BankAccount account =
                bank.createCurrentAccount(name, balance);

        if (account != null) {

            System.out.println("Current account created successfully!");

            System.out.println(
                "Your Account Number: " + account.getAccountNumber()
            );
        }
    }

    static void depositMoney() {

        BankAccount account = getAccount();

        if (account == null) return;

        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();

        if (account.deposit(amount)) {

            System.out.println("Deposit successful!");

        } else {

            System.out.println("Invalid deposit amount!");
        }
    }

    static void withdrawMoney() {

        BankAccount account = getAccount();

        if (account == null) return;

        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if (account.withdraw(amount)) {

            System.out.println("Withdrawal successful!");

        } else {

            System.out.println("Withdrawal failed!");
        }
    }

    static void checkBalance() {

        BankAccount account = getAccount();

        if (account == null) return;

        System.out.printf(
            "Available balance: Rs. %.2f%n",
            account.getBalance()
        );
    }

    static void transferMoney() {

        System.out.print("Enter sender account number: ");
        int sender = sc.nextInt();

        System.out.print("Enter receiver account number: ");
        int receiver = sc.nextInt();

        System.out.print("Enter transfer amount: ");
        double amount = sc.nextDouble();

        bank.transferMoney(sender, receiver, amount);
    }

    static void displayAccount() {

        BankAccount account = getAccount();

        if (account == null) return;

        account.displayDetails();
    }

    static void transactionHistory() {

        BankAccount account = getAccount();

        if (account == null) return;

        account.showTransactionHistory();
    }

    static BankAccount getAccount() {

        System.out.print("Enter account number: ");

        int number = sc.nextInt();

        BankAccount account = bank.findAccount(number);

        if (account == null) {

            System.out.println("Account not found!");
        }

        return account;
    }
}
