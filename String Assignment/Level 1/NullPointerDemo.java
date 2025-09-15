public class NullPointerDemo {
    public static void generateException() {
        String text = null;
        System.out.println(text.length()); // This throws NullPointerException
    }

    public static void handleException() {
        try {
            String text = null;
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("Handled NullPointerException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Uncomment to see exception
        // generateException();

        handleException();
    }
}