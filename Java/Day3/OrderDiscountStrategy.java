import java.util.Scanner;
interface DiscountStrategy { double apply(double amount); }
class RegularDiscount implements DiscountStrategy {
    public double apply(double amount) { return amount * 0.95; }
}
class PremiumDiscount implements DiscountStrategy {
    public double apply(double amount) { return amount * 0.85; }
}
public class OrderDiscountStrategy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next(); double amount = sc.nextDouble();
        if (amount < 0) { System.out.println("Invalid Amount"); return; }
        DiscountStrategy strategy = type.equalsIgnoreCase("P")
                ? new PremiumDiscount() : new RegularDiscount();
        System.out.printf("%.2f%n", strategy.apply(amount));
    }
}
