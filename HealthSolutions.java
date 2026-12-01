/** Health calculation solutions (18-21). General estimates only, not medical advice. */
public class HealthSolutions {

    public static void menu() {
        System.out.println("\nHEALTH CALCULATIONS");
        System.out.println("1. Body Mass Index (BMI)");
        System.out.println("2. Basal Metabolic Rate (BMR)");
        System.out.println("3. Maximum heart rate and target zone");
        System.out.println("4. Daily water intake estimate");
        System.out.println("0. Back");
        switch (Input.whole("Choose a problem: ")) {
            case 1: bmi(); break;
            case 2: bmr(); break;
            case 3: heartRate(); break;
            case 4: waterIntake(); break;
            case 0: break;
            default: Display.note("Invalid choice.");
        }
    }

    static void bmi() {
        Display.header("Body Mass Index (BMI)", "BMI = weight (kg) / height (m)^2");
        double w = Input.positive("Weight in kg: ");
        double h = Input.positive("Height in cm: ") / 100.0;
        double value = w / (h * h);
        Display.note("BMI = " + w + " / (" + h + ")^2");
        Display.answer("BMI", value);
        String category;
        if (value < 18.5) category = "Underweight";
        else if (value < 25) category = "Normal weight";
        else if (value < 30) category = "Overweight";
        else category = "Obese";
        Display.note("Category (adult guideline): " + category);
    }

    static void bmr() {
        Display.header("Basal Metabolic Rate (Mifflin-St Jeor)",
                "Male: 10w + 6.25h - 5a + 5    Female: 10w + 6.25h - 5a - 161");
        double w = Input.positive("Weight in kg: ");
        double h = Input.positive("Height in cm: ");
        double age = Input.positive("Age in years: ");
        String sex = Input.word("Sex (M/F): ").toUpperCase();
        double base = 10 * w + 6.25 * h - 5 * age;
        double result = sex.startsWith("F") ? base - 161 : base + 5;
        Display.answer("BMR (calories per day at rest)", result);
        Display.note("Estimated daily calories by activity level:");
        Display.note("  Sedentary        : " + Display.fmt(result * 1.2));
        Display.note("  Lightly active   : " + Display.fmt(result * 1.375));
        Display.note("  Moderately active: " + Display.fmt(result * 1.55));
        Display.note("  Very active      : " + Display.fmt(result * 1.725));
    }

    static void heartRate() {
        Display.header("Maximum heart rate and target zone",
                "Max HR = 220 - age    Target zone = 50% to 85% of Max HR");
        double age = Input.positive("Age in years: ");
        double max = 220 - age;
        Display.answer("Maximum heart rate (bpm)", max);
        Display.note("Target zone: " + Display.fmt(max * 0.50) + " to "
                + Display.fmt(max * 0.85) + " bpm");
    }

    static void waterIntake() {
        Display.header("Daily water intake estimate",
                "Water (liters) = weight (kg) x 0.033  (general estimate)");
        double w = Input.positive("Weight in kg: ");
        Display.answer("Suggested water intake (liters per day)", w * 0.033);
    }
}
