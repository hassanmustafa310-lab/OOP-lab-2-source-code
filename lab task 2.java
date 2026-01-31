import java.util.Scanner;

class BankAccount {
    int accountNumber;
    String accountHolderName;
    float balance;

    void deposit(float amount) {
        balance += amount;
        System.out.println("Successfully deposited: " + amount);
    }

    void withdraw(float amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Successfully withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void displayBalance() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        BankAccount b1 = new BankAccount();

        b1.accountHolderName = "Jaudat";
        b1.accountNumber = 98752;
        b1.balance = 729.6f;

        // formatting done by AI :)
        System.out.println("1. Deposit\n2. Withdraw\n3. Display Balance");
        System.out.print("Enter choice: ");
        int choice = s.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter amount to deposit: ");
                float depAmt = s.nextFloat();
                b1.deposit(depAmt);
                break;
            case 2:
                System.out.print("Enter amount to withdraw: ");
                float withAmt = s.nextFloat();
                b1.withdraw(withAmt);
                break;
            case 3:
                b1.displayBalance();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
}