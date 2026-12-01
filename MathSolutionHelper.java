/**
 * MathSolutionHelper (main class)
 * A console program for students who forget how to solve common math problems.
 * Pick a category, pick a problem, type in the required values, and the
 * program shows the formula, the steps, and the answer.
 *
 * 30 coded solutions:
 *   Geometry (7), Algebra (6), Speed/Distance/Time (4),
 *   Health (4), Percentage and Money (4), Statistics and Counting (5)
 *
 * Compile: javac *.java      Run: java MathSolutionHelper
 */
public class MathSolutionHelper {

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("      MATH SOLUTION HELPER");
        System.out.println("=====================================");
        boolean running = true;
        while (running) {
            System.out.println("\nMAIN MENU");
            System.out.println("1. Geometry");
            System.out.println("2. Algebra");
            System.out.println("3. Speed, Distance and Time");
            System.out.println("4. Health Calculations");
            System.out.println("5. Percentage and Money");
            System.out.println("6. Statistics and Counting");
            System.out.println("0. Exit");
            switch (Input.whole("Choose a category: ")) {
                case 1: GeometrySolutions.menu(); break;
                case 2: AlgebraSolutions.menu(); break;
                case 3: SpeedDistanceTimeSolutions.menu(); break;
                case 4: HealthSolutions.menu(); break;
                case 5: MoneySolutions.menu(); break;
                case 6: StatisticsSolutions.menu(); break;
                case 0: running = false; break;
                default: Display.note("Invalid choice. Try again.");
            }
        }
        System.out.println("Good luck with your studies!");
    }
}
