/** Algebra solutions (8-13). */
public class AlgebraSolutions {

    public static void menu() {
        System.out.println("\nALGEBRA");
        System.out.println("1. Linear equation (ax + b = c)");
        System.out.println("2. Quadratic equation (ax^2 + bx + c = 0)");
        System.out.println("3. Slope of a line");
        System.out.println("4. Distance between two points");
        System.out.println("5. Arithmetic sequence (nth term and sum)");
        System.out.println("6. Geometric sequence (nth term and sum)");
        System.out.println("0. Back");
        switch (Input.whole("Choose a problem: ")) {
            case 1: linearEquation(); break;
            case 2: quadraticEquation(); break;
            case 3: slope(); break;
            case 4: pointDistance(); break;
            case 5: arithmeticSequence(); break;
            case 6: geometricSequence(); break;
            case 0: break;
            default: Display.note("Invalid choice.");
        }
    }

    static void linearEquation() {
        Display.header("Linear equation", "ax + b = c  ->  x = (c - b) / a");
        double a = Input.number("a: ");
        double b = Input.number("b: ");
        double c = Input.number("c: ");
        if (a == 0) {
            Display.note(b == c
                    ? "Every x works (infinitely many solutions)."
                    : "No solution, because a = 0 and b is not equal to c.");
            return;
        }
        Display.note("x = (" + c + " - " + b + ") / " + a);
        Display.answer("x", (c - b) / a);
    }

    static void quadraticEquation() {
        Display.header("Quadratic equation", "x = (-b +/- sqrt(b^2 - 4ac)) / 2a");
        double a = Input.number("a: ");
        double b = Input.number("b: ");
        double c = Input.number("c: ");
        if (a == 0) {
            Display.note("a cannot be 0 for a quadratic equation.");
            return;
        }
        double d = b * b - 4 * a * c;
        Display.note("Discriminant = b^2 - 4ac = " + Display.fmt(d));
        if (d > 0) {
            Display.note("Two real roots.");
            Display.answer("x1", (-b + Math.sqrt(d)) / (2 * a));
            Display.answer("x2", (-b - Math.sqrt(d)) / (2 * a));
        } else if (d == 0) {
            Display.note("One repeated real root.");
            Display.answer("x", -b / (2 * a));
        } else {
            double real = -b / (2 * a);
            double imag = Math.abs(Math.sqrt(-d) / (2 * a));
            Display.note("Two complex roots.");
            Display.note("x1 = " + Display.fmt(real) + " + " + Display.fmt(imag) + "i");
            Display.note("x2 = " + Display.fmt(real) + " - " + Display.fmt(imag) + "i");
        }
    }

    static void slope() {
        Display.header("Slope of a line", "m = (y2 - y1) / (x2 - x1)");
        double x1 = Input.number("x1: ");
        double y1 = Input.number("y1: ");
        double x2 = Input.number("x2: ");
        double y2 = Input.number("y2: ");
        if (x2 == x1) {
            Display.note("The line is vertical, so the slope is undefined.");
            return;
        }
        Display.note("m = (" + y2 + " - " + y1 + ") / (" + x2 + " - " + x1 + ")");
        Display.answer("Slope", (y2 - y1) / (x2 - x1));
    }

    static void pointDistance() {
        Display.header("Distance between two points",
                "d = sqrt((x2 - x1)^2 + (y2 - y1)^2)");
        double x1 = Input.number("x1: ");
        double y1 = Input.number("y1: ");
        double x2 = Input.number("x2: ");
        double y2 = Input.number("y2: ");
        Display.note("d = sqrt((" + x2 + " - " + x1 + ")^2 + (" + y2 + " - " + y1 + ")^2)");
        Display.answer("Distance", Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2)));
    }

    static void arithmeticSequence() {
        Display.header("Arithmetic sequence", "an = a1 + (n - 1)d    Sn = n/2 x (a1 + an)");
        double a1 = Input.number("First term (a1): ");
        double d = Input.number("Common difference (d): ");
        int n = Input.positiveWhole("Number of terms (n): ");
        double an = a1 + (n - 1) * d;
        Display.note("an = " + a1 + " + (" + n + " - 1) x " + d);
        Display.answer("nth term", an);
        Display.answer("Sum of n terms", n / 2.0 * (a1 + an));
    }

    static void geometricSequence() {
        Display.header("Geometric sequence",
                "an = a1 x r^(n-1)    Sn = a1(1 - r^n) / (1 - r)");
        double a1 = Input.number("First term (a1): ");
        double r = Input.number("Common ratio (r): ");
        int n = Input.positiveWhole("Number of terms (n): ");
        Display.note("an = " + a1 + " x " + r + "^(" + n + " - 1)");
        Display.answer("nth term", a1 * Math.pow(r, n - 1));
        double sum = (r == 1) ? a1 * n : a1 * (1 - Math.pow(r, n)) / (1 - r);
        Display.answer("Sum of n terms", sum);
    }
}
