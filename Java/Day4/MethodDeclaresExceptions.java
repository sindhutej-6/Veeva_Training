import java.util.Scanner;
class InvalidArrayIndexException extends Exception { }
public class MethodDeclaresExceptions {
    static int getElement(int[] values, int index) throws InvalidArrayIndexException {
        if (index < 0 || index >= values.length) throw new InvalidArrayIndexException();
        return values[index];
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt(); int[] values = new int[size];
        for (int i = 0; i < size; i++) values[i] = sc.nextInt();
        int index = sc.nextInt();
        if (size == 0) { System.out.println("Empty array"); return; }
        try { System.out.println(getElement(values, index)); }
        catch (InvalidArrayIndexException e) { System.out.println("Invalid index"); }
    }
}
