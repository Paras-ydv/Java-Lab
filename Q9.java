// Create an enum with methods and variables (e.g., days of week, states). Demonstrate autoboxing/unboxing with wrapper classes.

enum Day {
    MONDAY("Start"), FRIDAY("Fun"), SUNDAY("Rest");

    String mood;
    Day(String mood) { this.mood = mood; }

    public void show() { System.out.println(this.mood); }
}

public class Q9 {
    public static void main(String[] args) {
        Day d = Day.FRIDAY;
        d.show();

        Integer a = 10; // autoboxing
        int b = a;      // unboxing
        System.out.println("a=" + a + ", b=" + b);
    }
}
