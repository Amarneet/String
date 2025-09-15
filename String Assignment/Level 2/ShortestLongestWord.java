import java.util.Scanner;

public class ShortestLongestWord {

    public static String[] manualSplit(String text) {
        int n = text.length();
        if (n == 0) return new String[0];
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

    public static int findLength(String s) {
        int cnt = 0;
        try { while (true) { s.charAt(cnt); cnt++; } } catch (StringIndexOutOfBoundsException e) {}
        return cnt;
    }

    // returns {minIndex, maxIndex} of words array
    public static int[] shortestAndLongest(String[][] wordLen) {
        if (wordLen.length == 0) return new int[]{-1,-1};
        int minIdx = 0, maxIdx = 0;
        for (int i = 1; i < wordLen.length; i++) {
            int len = Integer.parseInt(wordLen[i][1]);
            if (len < Integer.parseInt(wordLen[minIdx][1])) minIdx = i;
            if (len > Integer.parseInt(wordLen[maxIdx][1])) maxIdx = i;
        }
        return new int[]{minIdx, maxIdx};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a line: ");
        String line = sc.nextLine().trim();
        String[] words = manualSplit(line);
        String[][] table = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            table[i][0] = words[i];
            table[i][1] = String.valueOf(findLength(words[i]));
        }
        int[] res = shortestAndLongest(table);
        if (res[0] == -1) {
            System.out.println("No words found.");
        } else {
            System.out.println("Shortest word: " + table[res[0]][0] + " (length " + table[res[0]][1] + ")");
            System.out.println("Longest word: " + table[res[1]][0] + " (length " + table[res[1]][1] + ")");
        }
    }
}
