public class Display {

    public static void header(String title, String formula) {
        System.out.println("\n--- " + title + " ---");
        System.out.println("Formula: " + formula);
    }

    public static void answer(String label, double value) {
        System.out.println(">> " + label + " = " + fmt(value));
    }

    public static void note(String text) {
        System.out.println(text);
    }

    public static String fmt(double v) {
        return String.format("%.4f", v);
    }
}
