import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        Map<Character, Integer> frequency = new LinkedHashMap<>();

        for (char character : input.toCharArray()) {
            if (character != ' ') {
                frequency.put(character, frequency.getOrDefault(character, 0) + 1);
            }
        }

        for (char character : input.toCharArray()) {
            if (character != ' ' && frequency.get(character) == 1) {
                System.out.println(character);
                sc.close();
                return;
            }
        }

        System.out.println("None");
        sc.close();
    }
}
