import java.util.Scanner;
interface Payment { double pay(double amount); }
class CardPayment implements Payment {
    public double pay(double amount) { return amount * 1.02; }
}
class UpiPayment implements Payment {
    public double pay(double amount) { return amount; }
}
public class InterfaceBasedPayment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next(); double amount = sc.nextDouble();
        Payment payment = type.equalsIgnoreCase("C") ? new CardPayment() : new UpiPayment();
        System.out.printf("%.2f%n", payment.pay(amount));
    }
}
