import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LongestUniqueSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        Map<Character, Integer> lastSeen = new HashMap<>();
        int start = 0;
        int maximumLength = 0;

        for (int end = 0; end < input.length(); end++) {
            char current = input.charAt(end);

            if (lastSeen.containsKey(current) && lastSeen.get(current) >= start) {
                start = lastSeen.get(current) + 1;
            }

            lastSeen.put(current, end);
            maximumLength = Math.max(maximumLength, end - start + 1);
        }

        System.out.println(maximumLength);
        sc.close();
    }
}
