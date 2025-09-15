import java.util.Scanner;

public class VowelConsonantTable {

    public static String charType(char ch) {
        char c = ch;
        if (c >= 'A' && c <= 'Z') c = (char)(c + 32);
        if (c >= 'a' && c <= 'z') {
            if (c=='a'||c=='e'||c=='i'||c=='o'||c=='u') return "Vowel";
            return "Consonant";
        }
        return "Not a Letter";
    }

    public static String[][] analyzeChars(String text) {
        int n = text.length();
        String[][] out = new String[n][2];
        for (int i = 0; i < n; i++) {
            out[i][0] = String.valueOf(text.charAt(i));
            out[i][1] = charType(text.charAt(i));
        }
        return out;
    }

    public static void displayTable(String[][] table) {
        System.out.println("Char\tType");
        for (int i = 0; i < table.length; i++) {
            System.out.println(table[i][0] + "\t" + table[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        String[][] tbl = analyzeChars(text);
        displayTable(tbl);
    }
}
