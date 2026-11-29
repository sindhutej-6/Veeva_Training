import java.util.*;

public class StringRotationCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String first = sc.next();
        String second = sc.next();

        boolean isRotation = first.length() == second.length()
                && (first + first).contains(second);

        System.out.println(isRotation ? "Yes" : "No");
        sc.close();
    }
}
