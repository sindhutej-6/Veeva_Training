import java.util.Scanner;
import java.util.InputMismatchException;
public class SafeIntegerDivision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int first = sc.nextInt(), second = sc.nextInt();
            if (second == 0) System.out.println("Division by zero");
            else System.out.println(first / second);
        } catch (InputMismatchException e) {
            System.out.println("Invalid Input");
        }
    }
}
