import java.util.Scanner;
public class ParseCSVIntegerFields {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        try {
            String[] fields = line.split(",", -1);
            long sum = 0;
            for (String field : fields) {
                if (field.trim().isEmpty()) throw new NumberFormatException();
                sum += Integer.parseInt(field.trim());
            }
            System.out.println(sum);
        } catch (NumberFormatException e) { System.out.println("Invalid Data"); }
    }
}
