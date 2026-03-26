import java.util.Scanner;

public class StringCompression {

    public static String compress(String str) {

        StringBuilder result = new StringBuilder();

        int count = 1;

        for (int i = 1; i <= str.length(); i++) {

            if (i < str.length() && str.charAt(i) == str.charAt(i - 1)) {
                count++;
            } else {
                result.append(str.charAt(i - 1));
                result.append(count);
                count = 1;
            }
        }

        
        if (result.length() >= str.length()) {
            return str;
        }

        return result.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String input = sc.next();

        String output = compress(input);

        System.out.println("Compressed: " + output);

        sc.close();
    }
}