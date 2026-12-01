/** Percentage and money solutions (22-25). */
public class MoneySolutions {

    public static void menu() {
        System.out.println("\nPERCENTAGE AND MONEY");
        System.out.println("1. Percentage of a number");
        System.out.println("2. Percentage increase or decrease");
        System.out.println("3. Simple interest");
        System.out.println("4. Compound interest");
        System.out.println("0. Back");
        switch (Input.whole("Choose a problem: ")) {
            case 1: percentOf(); break;
            case 2: percentChange(); break;
            case 3: simpleInterest(); break;
            case 4: compoundInterest(); break;
            case 0: break;
            default: Display.note("Invalid choice.");
        }
    }

    static void percentOf() {
        Display.header("Percentage of a number", "Result = (percent / 100) x number");
        double p = Input.number("Percent: ");
        double n = Input.number("Number: ");
        Display.note("Result = (" + p + " / 100) x " + n);
        Display.answer("Result", p / 100.0 * n);
    }

    static void percentChange() {
        Display.header("Percentage increase or decrease", "Change % = (new - old) / old x 100");
        double oldV = Input.number("Old value (not 0): ");
        double newV = Input.number("New value: ");
        if (oldV == 0) {
            Display.note("Old value cannot be 0.");
            return;
        }
        double change = (newV - oldV) / oldV * 100;
        Display.note("Change % = (" + newV + " - " + oldV + ") / " + oldV + " x 100");
        Display.answer(change >= 0 ? "Percent increase" : "Percent decrease", Math.abs(change));
    }

    static void simpleInterest() {
        Display.header("Simple interest", "I = P x r x t    Total = P + I");
        double p = Input.positive("Principal (P): ");
        double r = Input.positive("Annual rate in percent: ");
        double t = Input.positive("Time in years: ");
        double interest = p * (r / 100) * t;
        Display.note("I = " + p + " x " + (r / 100) + " x " + t);
        Display.answer("Interest", interest);
        Display.answer("Total amount", p + interest);
    }

    static void compoundInterest() {
        Display.header("Compound interest", "A = P(1 + r/n)^(nt)");
        double p = Input.positive("Principal (P): ");
        double r = Input.positive("Annual rate in percent: ");
        int n = Input.positiveWhole("Times compounded per year (n): ");
        double t = Input.positive("Time in years: ");
        double amount = p * Math.pow(1 + (r / 100) / n, n * t);
        Display.note("A = " + p + " x (1 + " + (r / 100) + "/" + n + ")^(" + n + " x " + t + ")");
        Display.answer("Total amount", amount);
        Display.answer("Interest earned", amount - p);
    }
}
