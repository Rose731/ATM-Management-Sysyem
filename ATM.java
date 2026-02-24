import java.util.ArrayList;

public class ATM {

    private double balance;
    private final int pin;
    private final ArrayList<String> transactions;

    public ATM(int pin) {
        this.pin = pin;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: " + amount);
            System.out.println("Amount Deposited Successfully!");
        } else {
            System.out.println("Invalid Amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else if (amount <= 0) {
            System.out.println("Invalid Amount!");
        } else {
            balance -= amount;
            transactions.add("Withdrawn: " + amount);
            System.out.println("Please collect your cash!");
        }
    }

    public void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No Transactions Yet.");
        } else {
            System.out.println("Transaction History:");
            for (String t : transactions) {
                System.out.println(t);
            }
        }
    }
}
