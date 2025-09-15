import java.util.Scanner;

public class VowelConsonantCount {

    public static String charType(char ch) {
        // return "Vowel", "Consonant", "Not a Letter"
        char c = ch;
        if (c >= 'A' && c <= 'Z') c = (char)(c + 32); // to lower
        if (c >= 'a' && c <= 'z') {
            if (c=='a'||c=='e'||c=='i'||c=='o'||c=='u') return "Vowel";
            return "Consonant";
        }
        return "Not a Letter";
    }

    public static int[] countVowelsConsonants(String text) {
        int vowels = 0, consonants = 0;
        for (int i = 0; i < text.length(); i++) {
            String t = charType(text.charAt(i));
            if (t.equals("Vowel")) vowels++;
            else if (t.equals("Consonant")) consonants++;
        }
        return new int[]{vowels, consonants};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String line = sc.nextLine();
        int[] res = countVowelsConsonants(line);
        System.out.println("Vowels: " + res[0]);
        System.out.println("Consonants: " + res[1]);
    }
}
