import java.util.Random;
import java.util.Scanner;

public class VotingEligibility {

    public static int[] generateAges(int n) {
        Random r = new Random();
        int[] ages = new int[n];
        for (int i = 0; i < n; i++) {
            ages[i] = 10 + r.nextInt(90); // random 10..99
        }
        return ages;
    }

    public static String[][] eligibilityTable(int[] ages) {
        String[][] out = new String[ages.length][2];
        for (int i = 0; i < ages.length; i++) {
            int a = ages[i];
            boolean can = (a >= 18);
            if (a < 0) can = false;
            out[i][0] = String.valueOf(a);
            out[i][1] = String.valueOf(can);
        }
        return out;
    }

    public static void display(String[][] table) {
        System.out.println("Age\tCanVote");
        for (int i = 0; i < table.length; i++) {
            System.out.println(table[i][0] + "\t" + table[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        int[] ages = generateAges(n);
        String[][] table = eligibilityTable(ages);
        display(table);
    }
}
