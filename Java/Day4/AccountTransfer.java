import java.util.Scanner;
class InvalidAmountException extends Exception { }
class TransferInsufficientFundsException extends Exception { }
public class AccountTransfer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double source = sc.nextDouble(), destination = sc.nextDouble(), amount = sc.nextDouble();
        try {
            if (amount <= 0 || destination < 0) throw new InvalidAmountException();
            if (amount > source) throw new TransferInsufficientFundsException();
            source -= amount; destination += amount;
            System.out.printf("Source: %.2f%nDestination: %.2f%n", source, destination);
        } catch (InvalidAmountException e) { System.out.println("Invalid amount"); }
        catch (TransferInsufficientFundsException e) { System.out.println("Insufficient funds"); }
    }
}
