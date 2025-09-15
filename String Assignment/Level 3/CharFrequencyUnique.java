import java.util.Scanner;

public class CharFrequencyUnique {
    public static char[] uniqueChars(String s) {
        int n = s.length();
        char[] temp = new char[n];
        int size = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            boolean unique = true;
            for (int j = 0; j < i; j++) {
                if (s.charAt(j) == c) {
                    unique = false;
                    break;
                }
            }
            if (unique) temp[size++] = c;
        }
        char[] result = new char[size];
        for (int i = 0; i < size; i++) result[i] = temp[i];
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String s = sc.nextLine();
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) freq[s.charAt(i)]++;
        char[] uniques = uniqueChars(s);
        System.out.println("Character frequencies:");
        for (char c : uniques) {
            System.out.println(c + " : " + freq[c]);
        }
    }
}