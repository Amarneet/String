import java.util.Scanner;

public class SubstringExample {
    // Create substring manually
    public static String substringUsingCharAt(String text, int start, int end) {
        String result = "";
        for (int i = start; i < end && i < text.length(); i++) {
            result += text.charAt(i);
        }
        return result;
    }

    // Compare using charAt()
    public static boolean compareUsingCharAt(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.next();
        System.out.print("Enter start index: ");
        int start = sc.nextInt();
        System.out.print("Enter end index: ");
        int end = sc.nextInt();

        String manualSubstring = substringUsingCharAt(text, start, end);
        String builtinSubstring = text.substring(start, end);

        boolean areEqual = compareUsingCharAt(manualSubstring, builtinSubstring);

        System.out.println("Manual substring: " + manualSubstring);
        System.out.println("Built-in substring: " + builtinSubstring);
        System.out.println("Are equal? " + areEqual);
    }
}