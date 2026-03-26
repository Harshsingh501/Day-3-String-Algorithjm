import java.util.Scanner;

public class LongestSubstring {

    public static int lengthOfLongestSubstring(String s) {

        boolean[] visited = new boolean[256];

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char current = s.charAt(right);

            while (visited[current]) {
                visited[s.charAt(left)] = false;
                left++;
            }

            visited[current] = true;

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String input = sc.next();

        int result = lengthOfLongestSubstring(input);

        System.out.println("Longest substring length: " + result);

        sc.close();
    }
}