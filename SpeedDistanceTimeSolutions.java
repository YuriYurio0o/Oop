/** Speed, Distance and Time solutions (14-17). */
public class SpeedDistanceTimeSolutions {

    public static void menu() {
        System.out.println("\nSPEED, DISTANCE AND TIME");
        System.out.println("1. Find speed");
        System.out.println("2. Find distance");
        System.out.println("3. Find time");
        System.out.println("4. Average speed of a two-part trip");
        System.out.println("0. Back");
        switch (Input.whole("Choose a problem: ")) {
            case 1: findSpeed(); break;
            case 2: findDistance(); break;
            case 3: findTime(); break;
            case 4: averageSpeed(); break;
            case 0: break;
            default: Display.note("Invalid choice.");
        }
    }

    static void findSpeed() {
        Display.header("Find speed", "Speed = Distance / Time");
        double d = Input.positive("Distance: ");
        double t = Input.positive("Time: ");
        Display.note("Speed = " + d + " / " + t);
        Display.answer("Speed (distance units per time unit)", d / t);
    }

    static void findDistance() {
        Display.header("Find distance", "Distance = Speed x Time");
        double s = Input.positive("Speed: ");
        double t = Input.positive("Time: ");
        Display.note("Distance = " + s + " x " + t);
        Display.answer("Distance", s * t);
    }

    static void findTime() {
        Display.header("Find time", "Time = Distance / Speed");
        double d = Input.positive("Distance: ");
        double s = Input.positive("Speed: ");
        double t = d / s;
        Display.note("Time = " + d + " / " + s);
        Display.answer("Time (same unit as your speed)", t);
        int hours = (int) t;
        int minutes = (int) Math.round((t - hours) * 60);
        Display.note("If time is in hours: " + hours + " h " + minutes + " min");
    }

    static void averageSpeed() {
        Display.header("Average speed of a two-part trip",
                "Average speed = Total distance / Total time");
        double d1 = Input.positive("Distance of part 1: ");
        double s1 = Input.positive("Speed of part 1: ");
        double d2 = Input.positive("Distance of part 2: ");
        double s2 = Input.positive("Speed of part 2: ");
        double t1 = d1 / s1;
        double t2 = d2 / s2;
        Display.note("Time 1 = " + Display.fmt(t1) + ", Time 2 = " + Display.fmt(t2));
        Display.answer("Average speed", (d1 + d2) / (t1 + t2));
    }
}
