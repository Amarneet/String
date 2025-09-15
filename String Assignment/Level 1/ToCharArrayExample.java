import java.util.Scanner;

public class ToCharArrayExample {
    // Manual conversion
    public static char[] manualToCharArray(String text) {
        char[] result = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            result[i] = text.charAt(i);
        }
        return result;
    }

    // Compare two char arrays
    public static boolean compareCharArrays(char[] a, char[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.next();

        char[] manual = manualToCharArray(text);
        char[] builtin = text.toCharArray();

        boolean equal = compareCharArrays(manual, builtin);

        System.out.println("Manual conversion: " + new String(manual));
        System.out.println("Built-in conversion: " + new String(builtin));
        System.out.println("Arrays equal? " + equal);
    }
}