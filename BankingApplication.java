import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

class BankAccount {

    // Encapsulation
    private String accountHolder;
    private int accountNumber;
    private double balance;

    private String lastTransaction = "No transactions.";

    private ArrayList<String> transactionHistory = new ArrayList<>();

    // Constructor
    public BankAccount(String accountHolder, int accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Deposit
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid....");
            return;
        }

        balance += amount;

        lastTransaction = "Deposited Rs. " + amount;
        transactionHistory.add(lastTransaction);

        System.out.println("Deposit Successful......");
    }

    // Withdraw
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount.....");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient Balance.....");
            return;
        }

        balance -= amount;

        lastTransaction = "Withdrawn Rs. " + amount;
        transactionHistory.add(lastTransaction);

        System.out.println("Withdrawal Successful.....");
    }

    // Display Balance
    public void displayBalance() {

        System.out.println("\nAccount Details");
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Current Balance: Rs. " + balance);
    }

    // Last Transaction
    public void displayLastTransaction() {

        System.out.println("\nLast Transaction:");
        System.out.println(lastTransaction);
    }

    // Transaction History
    public void displayTransactionHistory() {

        System.out.println("\nTransaction History");

        if (transactionHistory.isEmpty()) {

            System.out.println("No transactions available.");

        } else {

            for (int i = 0; i < transactionHistory.size(); i++) {

                System.out.println((i + 1) + ". " + transactionHistory.get(i));

            }

        }

    }

}

public class BankingApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Create Bank Account");

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        BankAccount account = new BankAccount(name, accNo, balance);

        int choice = 0;

        while (choice != 6) {

            System.out.println("\nMENU");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Balance");
            System.out.println("4. Last Transaction");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            try {

                choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Deposit Amount: ");
                        double deposit = sc.nextDouble();

                        account.deposit(deposit);

                        break;

                    case 2:

                        System.out.print("Enter Withdrawal Amount: ");
                        double withdraw = sc.nextDouble();

                        account.withdraw(withdraw);

                        break;

                    case 3:

                        account.displayBalance();

                        break;

                    case 4:

                        account.displayLastTransaction();

                        break;

                    case 5:

                        account.displayTransactionHistory();

                        break;

                    case 6:

                        System.out.println("\nThank you for using the Banking System.");

                        break;

                    default:

                        System.out.println("Invalid Choice....");

                }

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid detail....");

                sc.next();

            }

        }

        sc.close();

    }

}