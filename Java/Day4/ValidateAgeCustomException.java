import java.util.Scanner;
class InvalidAgeException extends Exception { }
public class ValidateAgeCustomException {
    static void validate(int age) throws InvalidAgeException {
        if (age < 18 || age > 100) throw new InvalidAgeException();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try { validate(sc.nextInt()); System.out.println("Eligible"); }
        catch (InvalidAgeException e) { System.out.println("Invalid age"); }
    }
}
