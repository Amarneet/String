import java.util.Scanner;
import java.util.Arrays;

public class SplitAndCompare {

    public static int findLength(String s) {
        int count = 0;
        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {}
        return count;
    }

    // Manual split using charAt() and spaces
    public static String[] manualSplit(String text) {
        // count words
        int n = findLength(text);
        if (n == 0) return new String[0];
        int words = 1;
        for (int i = 0; i < n; i++) {
            if (text.charAt(i) == ' ') words++;
        }
        // collect start/end indices of words
        int[] starts = new int[words];
        int[] ends = new int[words];
        int w = 0;
        boolean inWord = false;
        for (int i = 0; i < n; i++) {
            char c = text.charAt(i);
            if (c != ' ' && !inWord) {
                starts[w] = i;
                inWord = true;
            }
            if ((c == ' ' || i == n-1) && inWord) {
                ends[w] = (c == ' ') ? i : i+1;
                w++;
                inWord = false;
            }
        }
        // build words
        String[] arr = new String[words];
        for (int i = 0; i < words; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = starts[i]; j < ends[i]; j++) sb.append(text.charAt(j));
            arr[i] = sb.toString();
        }
        return arr;
    }

    // Compare two String arrays
    public static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) if (!a[i].equals(b[i])) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a line of text: ");
        String line = sc.nextLine().trim();
        String[] manual = manualSplit(line);
        String[] builtin = line.split(" ");
        System.out.println("Manual split: " + Arrays.toString(manual));
        System.out.println("Built-in split: " + Arrays.toString(builtin));
        System.out.println("Are equal? " + compareArrays(manual, builtin));
    }
}
