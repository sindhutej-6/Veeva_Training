import java.util.*;

class BankAccount {
    private double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    double getBalance() {
        return balance;
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount(scanner.nextDouble());
        int operations = sc.nextInt();

        for (int i = 0; i < operations; i++) {
            String type = sc.next();
            double amount = sc.nextDouble();
            boolean accepted;

            if (type.equals("D")) {
                accepted = account.deposit(amount);
            } else {
                accepted = account.withdraw(amount);
            }

            if (accepted) {
                System.out.printf("%.2f%n", account.getBalance());
            } else {
                System.out.println("Invalid Transaction");
            }
        }

        sc.close();
    }
}
