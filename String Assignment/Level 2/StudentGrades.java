import java.util.Random;
import java.util.Scanner;
import java.lang.Math;

public class StudentGrades {

    // generates random two-digit scores (0..99) but ensure at least some range 0-100
    public static int[][] generateScores(int students) {
        Random r = new Random();
        int[][] scores = new int[students][3]; // physics, chemistry, maths
        for (int i = 0; i < students; i++) {
            scores[i][0] = 30 + r.nextInt(71); // 30..100 roughly
            scores[i][1] = 30 + r.nextInt(71);
            scores[i][2] = 30 + r.nextInt(71);
        }
        return scores;
    }

    public static double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }

    public static String[][] computeStats(int[][] scores) {
        int n = scores.length;
        String[][] out = new String[n][6]; // p,c,m,total,avg,perc,grade - we'll use columns 0..5 then grade separately
        for (int i = 0; i < n; i++) {
            int p = scores[i][0], c = scores[i][1], m = scores[i][2];
            int total = p + c + m;
            double avg = round2(total / 3.0);
            double perc = round2((total * 100.0) / 300.0);
            out[i][0] = String.valueOf(total);
            out[i][1] = String.valueOf(avg);
            out[i][2] = String.valueOf(perc);
        }
        return out;
    }

    public static String gradeFor(double perc) {
        // Example grading: >=90 A, >=75 B, >=60 C, >=50 D, else F
        if (perc >= 90) return "A";
        if (perc >= 75) return "B";
        if (perc >= 60) return "C";
        if (perc >= 50) return "D";
        return "F";
    }

    public static void displayScorecard(int[][] scores, String[][] stats) {
        System.out.println("Idx\tP\tC\tM\tTotal\tAvg\tPerc\tGrade");
        for (int i = 0; i < scores.length; i++) {
            int p = scores[i][0], c = scores[i][1], m = scores[i][2];
            int total = Integer.parseInt(stats[i][0]);
            double avg = Double.parseDouble(stats[i][1]);
            double perc = Double.parseDouble(stats[i][2]);
            String g = gradeFor(perc);
            System.out.println((i+1) + "\t" + p + "\t" + c + "\t" + m + "\t" + total + "\t" + avg + "\t" + perc + "\t" + g);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        int[][] scores = generateScores(n);
        String[][] stats = computeStats(scores);
        displayScorecard(scores, stats);
    }
}
