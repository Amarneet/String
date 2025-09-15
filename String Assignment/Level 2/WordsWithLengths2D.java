import java.util.Scanner;

public class WordsWithLengths2D {

    // manual split (reuses Quick logic)
    public static String[] manualSplit(String text) {
        int n = text.length();
        if (n == 0) return new String[0];
        // count words (consecutive non-space sequences)
        int words = 0;
        boolean inWord = false;
        for (int i = 0; i < n; i++) {
            if (text.charAt(i) != ' ' && !inWord) { inWord = true; words++; }
            if (text.charAt(i) == ' ') inWord = false;
        }
        String[] arr = new String[words];
        int idx = 0;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            char c = text.charAt(i);
            if (c != ' ') sb.append(c);
            if ((c == ' ' || i == n-1) && sb.length() > 0) {
                arr[idx++] = sb.toString();
                sb.setLength(0);
            }
        }
        return arr;
    }

    // find length without length()
    public static int findLength(String s) {
        int cnt = 0;
        try {
            while (true) { s.charAt(cnt); cnt++; }
        } catch (StringIndexOutOfBoundsException e) {}
        return cnt;
    }

    public static String[][] wordsWithLengths(String[] words) {
        String[][] out = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            out[i][0] = words[i];
            out[i][1] = String.valueOf(findLength(words[i]));
        }
        return out;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a line: ");
        String line = sc.nextLine();
        String[] words = manualSplit(line);
        String[][] table = wordsWithLengths(words);
        System.out.println("Word\tLength");
        for (int i = 0; i < table.length; i++) {
            System.out.println(table[i][0] + "\t" + Integer.parseInt(table[i][1]));
        }
    }
}
