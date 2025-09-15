import java.util.Scanner;

public class DeckOfCards {
    static String[] suits = {"Hearts","Diamonds","Clubs","Spades"};
    static String[] ranks = {"2","3","4","5","6","7","8","9","10","Jack","Queen","King","Ace"};

    public static String[] initDeck() {
        int n = suits.length * ranks.length;
        String[] deck = new String[n];
        int index = 0;
        for (String suit : suits) {
            for (String rank : ranks) {
                deck[index++] = rank + " of " + suit;
            }
        }
        return deck;
    }

    public static void shuffle(String[] deck) {
        for (int i = 0; i < deck.length; i++) {
            int r = i + (int)(Math.random() * (deck.length - i));
            String temp = deck[i];
            deck[i] = deck[r];
            deck[r] = temp;
        }
    }

    public static String[][] distribute(String[] deck, int players, int cardsEach) {
        if (players * cardsEach > deck.length) return null;
        String[][] hands = new String[players][cardsEach];
        int index = 0;
        for (int i = 0; i < players; i++) {
            for (int j = 0; j < cardsEach; j++) {
                hands[i][j] = deck[index++];
            }
        }
        return hands;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of players: ");
        int players = sc.nextInt();
        System.out.print("Enter number of cards each: ");
        int cardsEach = sc.nextInt();
        String[] deck = initDeck();
        shuffle(deck);
        String[][] hands = distribute(deck, players, cardsEach);
        if (hands == null) {
            System.out.println("Not enough cards to distribute.");
            return;
        }
        for (int i = 0; i < players; i++) {
            System.out.println("Player " + (i+1) + ":");
            for (int j = 0; j < cardsEach; j++) {
                System.out.println("  " + hands[i][j]);
            }
        }
    }
}