import java.util.Scanner;

public class PalindromeCheck {
    public static boolean isPalindrome1(String s) {
        int start = 0, end = s.length() - 1;
        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }

    public static boolean isPalindrome2(String s, int start, int end) {
        if (start >= end) return true;
        if (s.charAt(start) != s.charAt(end)) return false;
        return isPalindrome2(s, start + 1, end - 1);
    }

    public static boolean isPalindrome3(String s) {
        char[] original = s.toCharArray();
        char[] reverse = new char[original.length];
        for (int i = 0; i < original.length; i++) {
            reverse[i] = s.charAt(original.length - 1 - i);
        }
        for (int i = 0; i < original.length; i++) {
            if (original[i] != reverse[i]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        System.out.println("Logic1: " + isPalindrome1(text));
        System.out.println("Logic2: " + isPalindrome2(text, 0, text.length()-1));
        System.out.println("Logic3: " + isPalindrome3(text));
    }
}