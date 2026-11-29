import java.util.*;

public class CalculatorMO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op = sc.nextInt();
        CalculatorMO ob = new CalculatorMO();
        if (op == 1) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println(ob.calculate(a, b));
        } else if (op == 2) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            System.out.println(ob.calculate(a, b, c));
        } else if (op == 3) {
            double a = sc.nextDouble();
            double b = sc.nextDouble();
            System.out.println(ob.calculate(a, b));
        }
    }

    public int calculate(int a, int b) {
        return a + b;
    }

    public int calculate(int a, int b, int c) {
        return a + b + c;
    }

    public double calculate(double a, double b) {
        return a + b;
    }
}
