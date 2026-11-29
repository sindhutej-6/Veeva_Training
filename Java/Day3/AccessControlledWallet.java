import java.util.Scanner;
class Wallet {
    private double balance;
    Wallet(double balance) { this.balance = balance; }
    String deposit(double amount) {
        if (amount <= 0) return "Invalid Amount";
        balance += amount; return String.format("%.2f", balance);
    }
    String withdraw(double amount) {
        if (amount <= 0) return "Invalid Amount";
        if (amount > balance) return "Insufficient Balance";
        balance -= amount; return String.format("%.2f", balance);
    }
}
public class AccessControlledWallet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Wallet wallet = new Wallet(sc.nextDouble());
        int count = sc.nextInt();
        for (int i = 0; i < count; i++) {
            String operation = sc.next(); double amount = sc.nextDouble();
            System.out.println(operation.equalsIgnoreCase("D")
                    ? wallet.deposit(amount) : wallet.withdraw(amount));
        }
    }
}
