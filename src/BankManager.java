import java.util.ArrayList;
import java.util.Random;

public class BankManager {

    private ArrayList<BankAccount> accounts = new ArrayList<>();
    private Random random = new Random();

    // Generate unique account number
    private String generateAccountNumber() {

        String accountNumber;

        do {
            long number = 1000000000L + (long) (random.nextDouble() * 9000000000L);
            accountNumber = String.valueOf(number);

        } while (findAccountByNumber(accountNumber) != null);

        return accountNumber;
    }

    public void createAccount(String name, double initialBalance) {

        if (initialBalance < 0) {
            System.out.println("Error: Initial balance cannot be negative.");
            return;
        }

        String accountNumber = generateAccountNumber();

        BankAccount account = new BankAccount(name, accountNumber, initialBalance);

        accounts.add(account);

        System.out.println("\nAccount Created Successfully!");
        System.out.println("Generated Account Number : " + accountNumber);
    }

    public BankAccount findAccountByNumber(String accountNumber) {

        for (BankAccount account : accounts) {

            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }

    public void depositToAccount(String accountNumber, double amount) {

        BankAccount account = findAccountByNumber(accountNumber);

        if (account == null) {
            System.out.println("Error: Account not found.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Error: Invalid amount.");
            return;
        }

        account.deposit(amount);

        System.out.println("Deposit Successful.");
        System.out.println("New Balance : ₹" + account.getBalance());
    }

    public void withdrawFromAccount(String accountNumber, double amount) {

        BankAccount account = findAccountByNumber(accountNumber);

        if (account == null) {
            System.out.println("Error: Account not found.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Error: Invalid amount.");
            return;
        }

        if (account.withdraw(amount)) {

            System.out.println("Withdrawal Successful.");
            System.out.println("Remaining Balance : ₹" + account.getBalance());

        } else {

            System.out.println("Error: Insufficient funds.");
        }
    }

    public void showBalance(String accountNumber) {

        BankAccount account = findAccountByNumber(accountNumber);

        if (account == null) {
            System.out.println("Error: Account not found.");
            return;
        }

        System.out.println("\n========== BALANCE ==========");
        System.out.println("Account Holder : " + account.getName());
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Current Balance : ₹" + account.getBalance());
    }

    public void showAccountDetails(String accountNumber) {

        BankAccount account = findAccountByNumber(accountNumber);

        if (account == null) {
            System.out.println("Error: Account not found.");
            return;
        }

        account.displayDetails();
    }
}