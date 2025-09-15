import java.util.Scanner;

public class TrimUsingCharAt {

    // returns {start, endExclusive}
    public static int[] trimIndices(String s) {
        int n = s.length();
        int start = 0;
        while (start < n && s.charAt(start) == ' ') start++;
        int end = n - 1;
        while (end >= 0 && s.charAt(end) == ' ') end--;
        return new int[]{start, end+1};
    }

    public static String substringUsingCharAt(String s, int start, int end) {
        StringBuilder sb = new StringBuilder();
        for (int i = start; i < end; i++) sb.append(s.charAt(i));
        return sb.toString();
    }

    public static boolean compareUsingCharAt(String a, String b) {
        if (a.length() != b.length()) return false;
        for (int i = 0; i < a.length(); i++) if (a.charAt(i) != b.charAt(i)) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text with spaces: ");
        String s = sc.nextLine();
        int[] idx = trimIndices(s);
        String manualTrim = substringUsingCharAt(s, idx[0], idx[1]);
        String builtin = s.trim();
        System.out.println("Manual trimmed: [" + manualTrim + "]");
        System.out.println("Built-in trimmed: [" + builtin + "]");
        System.out.println("Are equal? " + compareUsingCharAt(manualTrim, builtin));
    }
}
