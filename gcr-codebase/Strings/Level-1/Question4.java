public class Question4 {
    static void generateException() {
        String text = "Hello World";
        System.out.println(text.length());
    }

    static void handleException() {
        String text = "Hello World";

        try {
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException Handled");
        }
    }

    public static void main(String[] args) {
        handleException();
    }
}
