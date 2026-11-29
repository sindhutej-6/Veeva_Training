import java.util.Scanner;
public class FinallyExecutionTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String value = sc.next();
        try { System.out.println("Parsed value: " + Integer.parseInt(value)); }
        catch (NumberFormatException e) { System.out.println("Invalid number"); }
        finally { System.out.println("Cleanup completed"); }
    }
}
