import java.math.BigInteger;
import java.util.Arrays;

/** Statistics and counting solutions (26-30). */
public class StatisticsSolutions {

    public static void menu() {
        System.out.println("\nSTATISTICS AND COUNTING");
        System.out.println("1. Mean (average)");
        System.out.println("2. Median");
        System.out.println("3. Standard deviation");
        System.out.println("4. Permutation (nPr)");
        System.out.println("5. Combination (nCr)");
        System.out.println("0. Back");
        switch (Input.whole("Choose a problem: ")) {
            case 1: mean(); break;
            case 2: median(); break;
            case 3: standardDeviation(); break;
            case 4: permutation(); break;
            case 5: combination(); break;
            case 0: break;
            default: Display.note("Invalid choice.");
        }
    }

    private static double sum(double[] data) {
        double s = 0;
        for (double v : data) s += v;
        return s;
    }

    static void mean() {
        Display.header("Mean (average)", "Mean = sum of values / number of values");
        double[] data = Input.numberList();
        Display.note("Sum = " + Display.fmt(sum(data)) + ", Count = " + data.length);
        Display.answer("Mean", sum(data) / data.length);
    }

    static void median() {
        Display.header("Median", "Sort the values, then take the middle one "
                + "(or the average of the two middle ones)");
        double[] data = Input.numberList();
        double[] sorted = data.clone();
        Arrays.sort(sorted);
        Display.note("Sorted: " + Arrays.toString(sorted));
        int n = sorted.length;
        double result = (n % 2 == 1)
                ? sorted[n / 2]
                : (sorted[n / 2 - 1] + sorted[n / 2]) / 2.0;
        Display.answer("Median", result);
    }

    static void standardDeviation() {
        Display.header("Standard deviation",
                "Population: sqrt(sum((x - mean)^2) / N)    "
                + "Sample: sqrt(sum((x - mean)^2) / (N - 1))");
        double[] data = Input.numberList();
        double mean = sum(data) / data.length;
        double squares = 0;
        for (double v : data) squares += (v - mean) * (v - mean);
        Display.answer("Mean", mean);
        Display.answer("Population standard deviation", Math.sqrt(squares / data.length));
        if (data.length > 1) {
            Display.answer("Sample standard deviation", Math.sqrt(squares / (data.length - 1)));
        } else {
            Display.note("Sample standard deviation needs at least 2 values.");
        }
    }

    static void permutation() {
        Display.header("Permutation (order matters)", "nPr = n! / (n - r)!");
        int n = Input.positiveWhole("n (total items): ");
        int r = Input.whole("r (items chosen): ");
        if (r < 0 || r > n) {
            Display.note("r must be between 0 and n.");
            return;
        }
        BigInteger result = BigInteger.ONE;
        for (int i = n; i > n - r; i--) result = result.multiply(BigInteger.valueOf(i));
        Display.note("nPr = " + n + "! / " + (n - r) + "!");
        Display.note(">> Permutations = " + result);
    }

    static void combination() {
        Display.header("Combination (order does not matter)", "nCr = n! / (r! x (n - r)!)");
        int n = Input.positiveWhole("n (total items): ");
        int r = Input.whole("r (items chosen): ");
        if (r < 0 || r > n) {
            Display.note("r must be between 0 and n.");
            return;
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 1; i <= r; i++) {
            result = result.multiply(BigInteger.valueOf(n - r + i))
                           .divide(BigInteger.valueOf(i));
        }
        Display.note("nCr = " + n + "! / (" + r + "! x " + (n - r) + "!)");
        Display.note(">> Combinations = " + result);
    }
}