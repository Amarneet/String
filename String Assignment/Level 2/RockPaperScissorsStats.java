import java.util.Scanner;
import java.util.Random;

public class RockPaperScissorsStats {

    public static String computerChoice() {
        int r = (int)(Math.random() * 3); // 0,1,2
        if (r == 0) return "rock";
        if (r == 1) return "paper";
        return "scissors";
    }

    public static String winner(String user, String comp) {
        if (user.equals(comp)) return "draw";
        if (user.equals("rock") && comp.equals("scissors")) return "user";
        if (user.equals("scissors") && comp.equals("paper")) return "user";
        if (user.equals("paper") && comp.equals("rock")) return "user";
        return "computer";
    }

    public static String[][] statsTable(String[][] rounds, int userWins, int compWins, int draws) {
        int total = rounds.length;
        double userPerc = total==0?0: (userWins * 100.0 / total);
        double compPerc = total==0?0: (compWins * 100.0 / total);
        String[][] table = new String[total+2][3]; // each round + summary rows
        for (int i = 0; i < total; i++) {
            System.arraycopy(rounds[i], 0, table[i], 0, 3);
        }
        table[total][0] = "UserWins"; table[total][1] = String.valueOf(userWins); table[total][2] = String.format("%.2f%%", userPerc);
        table[total+1][0] = "CompWins"; table[total+1][1] = String.valueOf(compWins); table[total+1][2] = String.format("%.2f%%", compPerc);
        return table;
    }

    public static void displayTable(String[][] table) {
        System.out.println("User\tComp\tWinner");
        for (int i = 0; i < table.length; i++) {
            System.out.println(table[i][0] + "\t" + table[i][1] + "\t" + (table[i][2]==null?"":table[i][2]));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of games: ");
        int n = sc.nextInt();
        sc.nextLine();
        String[][] rounds = new String[n][3];
        int userWins=0, compWins=0, draws=0;
        for (int i = 0; i < n; i++) {
            System.out.print("Enter choice for game " + (i+1) + " (rock/paper/scissors): ");
            String user = sc.next().toLowerCase();
            String comp = computerChoice();
            String win = winner(user, comp);
            if (win.equals("user")) userWins++;
            else if (win.equals("computer")) compWins++;
            else draws++;
            rounds[i][0] = user; rounds[i][1] = comp; rounds[i][2] = win;
        }
        String[][] table = statsTable(rounds, userWins, compWins, draws);
        displayTable(table);
    }
}
