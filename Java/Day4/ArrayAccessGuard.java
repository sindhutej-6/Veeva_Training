import java.util.Scanner;
public class ArrayAccessGuard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt(); int[] values = new int[size];
        for (int i = 0; i < size; i++) values[i] = sc.nextInt();
        int index = sc.nextInt();
        try { System.out.println(values[index]); }
        catch (ArrayIndexOutOfBoundsException e) { System.out.println("Index out of range"); }
    }
}
