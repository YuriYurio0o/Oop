/** Geometry solutions (1-7). */
public class GeometrySolutions {

    public static void menu() {
        System.out.println("\nGEOMETRY");
        System.out.println("1. Area of a rectangle");
        System.out.println("2. Area of a triangle");
        System.out.println("3. Area of a circle");
        System.out.println("4. Circumference of a circle");
        System.out.println("5. Hypotenuse (Pythagorean theorem)");
        System.out.println("6. Volume of a cylinder");
        System.out.println("7. Volume of a sphere");
        System.out.println("0. Back");
        switch (Input.whole("Choose a problem: ")) {
            case 1: rectangleArea(); break;
            case 2: triangleArea(); break;
            case 3: circleArea(); break;
            case 4: circleCircumference(); break;
            case 5: pythagorean(); break;
            case 6: cylinderVolume(); break;
            case 7: sphereVolume(); break;
            case 0: break;
            default: Display.note("Invalid choice.");
        }
    }

    static void rectangleArea() {
        Display.header("Area of a rectangle", "Area = length x width");
        double l = Input.positive("Length: ");
        double w = Input.positive("Width: ");
        Display.note("Area = " + l + " x " + w);
        Display.answer("Area", l * w);
    }

    static void triangleArea() {
        Display.header("Area of a triangle", "Area = 1/2 x base x height");
        double b = Input.positive("Base: ");
        double h = Input.positive("Height: ");
        Display.note("Area = 1/2 x " + b + " x " + h);
        Display.answer("Area", 0.5 * b * h);
    }

    static void circleArea() {
        Display.header("Area of a circle", "Area = pi x r^2");
        double r = Input.positive("Radius: ");
        Display.note("Area = pi x " + r + "^2");
        Display.answer("Area", Math.PI * r * r);
    }

    static void circleCircumference() {
        Display.header("Circumference of a circle", "C = 2 x pi x r");
        double r = Input.positive("Radius: ");
        Display.note("C = 2 x pi x " + r);
        Display.answer("Circumference", 2 * Math.PI * r);
    }

    static void pythagorean() {
        Display.header("Hypotenuse", "c = sqrt(a^2 + b^2)");
        double a = Input.positive("Side a: ");
        double b = Input.positive("Side b: ");
        Display.note("c = sqrt(" + a + "^2 + " + b + "^2)");
        Display.answer("Hypotenuse", Math.sqrt(a * a + b * b));
    }

    static void cylinderVolume() {
        Display.header("Volume of a cylinder", "V = pi x r^2 x h");
        double r = Input.positive("Radius: ");
        double h = Input.positive("Height: ");
        Display.note("V = pi x " + r + "^2 x " + h);
        Display.answer("Volume", Math.PI * r * r * h);
    }

    static void sphereVolume() {
        Display.header("Volume of a sphere", "V = 4/3 x pi x r^3");
        double r = Input.positive("Radius: ");
        Display.note("V = 4/3 x pi x " + r + "^3");
        Display.answer("Volume", (4.0 / 3.0) * Math.PI * Math.pow(r, 3));
    }
}