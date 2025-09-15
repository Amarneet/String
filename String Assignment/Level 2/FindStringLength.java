import java.util.Scanner;

public class FindStringLength {
    // Returns length without using length()
    public static int findLength(String s) {
        int count = 0;
        try {
            while (true) {
                s.charAt(count); // will throw when count == length
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // reached end
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string (single token): ");
        String text = sc.next();
        int manual = findLength(text);
        int builtin = text.length();
        System.out.println("Length (manual): " + manual);
        System.out.println("Length (built-in): " + builtin);
    }
}
