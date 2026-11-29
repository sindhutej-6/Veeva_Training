import java.util.Scanner;
class InsufficientFundsException extends Exception { }
class Account {
    double balance;
    Account(double balance) { this.balance = balance; }
    void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) throw new InsufficientFundsException();
        balance -= amount;
    }
}
public class InsufficientFundsException1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account account = new Account(sc.nextDouble()); double amount = sc.nextDouble();
        try { account.withdraw(amount); System.out.printf("%.2f%n", account.balance); }
        catch (InsufficientFundsException e) { System.out.println("Insufficient funds"); }
    }
}
