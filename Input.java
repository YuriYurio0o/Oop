import java.util.Scanner;

/** Handles all keyboard input with validation. */
public class Input {

    private static final Scanner in = new Scanner(System.in);

    public static double number(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(in.next());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static double positive(String prompt) {
        while (true) {
            double v = number(prompt);
            if (v > 0) return v;
            System.out.println("Value must be greater than 0.");
        }
    }

    public static int whole(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(in.next());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    public static int positiveWhole(String prompt) {
        while (true) {
            int v = whole(prompt);
            if (v > 0) return v;
            System.out.println("Value must be a whole number greater than 0.");
        }
    }

    public static String word(String prompt) {
        System.out.print(prompt);
        return in.next().trim();
    }

    /** Reads a list of numbers: asks how many, then each value. */
    public static double[] numberList() {
        int n = positiveWhole("How many numbers? ");
        double[] data = new double[n];
        for (int i = 0; i < n; i++) {
            data[i] = number("Number " + (i + 1) + ": ");
        }
        return data;
    }
}
