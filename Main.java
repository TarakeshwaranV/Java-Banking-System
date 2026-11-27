
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static Bank bank = new Bank();

    static Admin admin = new Admin("admin", "admin123");

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       JAVA BANKING SYSTEM");
            System.out.println("================================");

            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("0. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    adminLogin();
                    break;

                case 2:
                    customerLogin();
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

    // ---------------- ADMIN LOGIN ----------------

    static void adminLogin() {

        System.out.print("Enter admin username: ");
        String username = sc.nextLine();

        System.out.print("Enter admin password: ");
        String password = sc.nextLine();

        if (admin.login(username, password)) {

            System.out.println("\nAdmin login successful!");

            adminMenu();

        } else {

            System.out.println("Invalid username or password!");
        }
    }

    // ---------------- ADMIN MENU ----------------

    static void adminMenu() {

        int choice;

        do {

            System.out.println("\n========== ADMIN MENU ==========");

            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Display All Accounts");
            System.out.println("4. Search Account");
            System.out.println("5. Total Accounts");
            System.out.println("0. Logout");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    createSavings();
                    break;

                case 2:
                    createCurrent();
                    break;

                case 3:
                    bank.displayAllAccounts();
                    break;

                case 4:
                    searchAccount();
                    break;

                case 5:
                    bank.showTotalAccounts();
                    break;

                case 0:
                    System.out.println("Admin logged out.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // ---------------- CREATE SAVINGS ----------------

    static void createSavings() {

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        double balance = readDouble("Enter initial balance: ");

        String pin = readPin();

        if (pin == null) {
            return;
        }

        BankAccount account =
                bank.createSavingsAccount(name, balance, pin);

        if (account != null) {

            System.out.println("\nSavings account created successfully!");

            System.out.println(
                "Account Number: " + account.getAccountNumber()
            );
        }
    }

    // ---------------- CREATE CURRENT ----------------

    static void createCurrent() {

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        double balance = readDouble("Enter initial balance: ");

        String pin = readPin();

        if (pin == null) {
            return;
        }

        BankAccount account =
                bank.createCurrentAccount(name, balance, pin);

        if (account != null) {

            System.out.println("\nCurrent account created successfully!");

            System.out.println(
                "Account Number: " + account.getAccountNumber()
            );
        }
    }

    // ---------------- SEARCH ACCOUNT ----------------

    static void searchAccount() {

        int number = readInt("Enter account number: ");

        BankAccount account = bank.findAccount(number);

        if (account == null) {

            System.out.println("Account not found!");

        } else {

            account.displayDetails();
        }
    }

    // ---------------- CUSTOMER LOGIN ----------------

    static void customerLogin() {

        int accountNumber = readInt("Enter account number: ");

        System.out.print("Enter your PIN: ");
        String pin = sc.nextLine();

        Customer customer =
                bank.authenticateCustomer(accountNumber, pin);

        if (customer != null) {

            System.out.println("\nCustomer login successful!");

            customerMenu(customer, accountNumber);
        }
    }

    // ---------------- CUSTOMER MENU ----------------

    static void customerMenu(Customer customer, int accountNumber) {

        int choice;

        do {

            System.out.println("\n========== CUSTOMER MENU ==========");

            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Transaction History");
            System.out.println("6. Account Details");
            System.out.println("0. Logout");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    customer.checkBalance();
                    break;

                case 2:
                    depositMoney(customer);
                    break;

                case 3:
                    withdrawMoney(customer);
                    break;

                case 4:
                    transferMoney(accountNumber);
                    break;

                case 5:
                    showHistory(accountNumber);
                    break;

                case 6:
                    showCustomerDetails(accountNumber);
                    break;

                case 0:
                    System.out.println("Customer logged out.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // ---------------- DEPOSIT ----------------

    static void depositMoney(Customer customer) {

        double amount = readDouble("Enter deposit amount: ");

        if (customer.deposit(amount)) {

            System.out.println("Deposit successful!");

        } else {

            System.out.println("Invalid deposit amount!");
        }
    }

    // ---------------- WITHDRAW ----------------

    static void withdrawMoney(Customer customer) {

        double amount = readDouble("Enter withdrawal amount: ");

        if (customer.withdraw(amount)) {

            System.out.println("Withdrawal successful!");

        } else {

            System.out.println("Withdrawal failed!");
        }
    }

    // ---------------- TRANSFER ----------------

    static void transferMoney(int senderNumber) {

        int receiverNumber =
                readInt("Enter receiver account number: ");

        double amount =
                readDouble("Enter transfer amount: ");

        bank.transferMoney(senderNumber, receiverNumber, amount);
    }

    // ---------------- TRANSACTION HISTORY ----------------

    static void showHistory(int accountNumber) {

        BankAccount account = bank.findAccount(accountNumber);

        if (account != null) {
            account.showTransactionHistory();
        }
    }

    // ---------------- ACCOUNT DETAILS ----------------

    static void showCustomerDetails(int accountNumber) {

        BankAccount account = bank.findAccount(accountNumber);

        if (account != null) {
            account.displayDetails();
        }
    }

    // ---------------- PIN VALIDATION ----------------

    static String readPin() {

        System.out.print("Create a 4-digit PIN: ");

        String pin = sc.nextLine();

        if (!pin.matches("\\d{4}")) {

            System.out.println("PIN must contain exactly 4 digits!");

            return null;
        }

        return pin;
    }

    // ---------------- INPUT HELPERS ----------------

    static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {

                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid whole number!");
            }
        }
    }

    static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            try {

                return Double.parseDouble(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid amount!");
            }
        }
    }
}
