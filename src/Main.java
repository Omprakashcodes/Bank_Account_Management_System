import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankManager manager = new BankManager();

        while (true) {

            System.out.println("\n==================================");
            System.out.println("     BANK ACCOUNT MANAGEMENT");
            System.out.println("==================================");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. View Account Details");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input!");
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter Customer Name : ");
                    String name = sc.nextLine();

                    double balance;

                    try {

                        System.out.print("Enter Initial Balance : ");
                        balance = Double.parseDouble(sc.nextLine());

                    } catch (Exception e) {

                        System.out.println("Invalid amount.");
                        break;
                    }

                    manager.createAccount(name, balance);
                    break;

                case 2:

                    System.out.print("Enter Account Number : ");
                    String accountNumber = sc.nextLine();

                    try {

                        System.out.print("Enter Amount to Deposit : ");
                        double amount = Double.parseDouble(sc.nextLine());

                        manager.depositToAccount(accountNumber, amount);

                    } catch (Exception e) {

                        System.out.println("Invalid amount.");
                    }

                    break;

                case 3:

                    System.out.print("Enter Account Number : ");
                    accountNumber = sc.nextLine();

                    try {

                        System.out.print("Enter Amount to Withdraw : ");
                        double amount = Double.parseDouble(sc.nextLine());

                        manager.withdrawFromAccount(accountNumber, amount);

                    } catch (Exception e) {

                        System.out.println("Invalid amount.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Account Number : ");
                    accountNumber = sc.nextLine();

                    manager.showBalance(accountNumber);
                    break;

                case 5:

                    System.out.print("Enter Account Number : ");
                    accountNumber = sc.nextLine();

                    manager.showAccountDetails(accountNumber);
                    break;

                case 6:

                    System.out.println("Thank You For Using Bank Account Management System.");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}