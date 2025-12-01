// ⁠Implement multilevel inheritance (e.g., ⁠ Person → Student → Graduate ⁠). Demonstrate method overriding and calling parent methods using ⁠super ⁠.

class Person {
    void info() { System.out.println("Person Info"); }
}

class Student extends Person {
    void info() {
        super.info();
        System.out.println("Student Info");
    }
}

class Graduate extends Student {
    void info() {
        super.info();
        System.out.println("Graduate Info");
    }
}

public class Q3 {
    public static void main(String[] args) {
        Graduate g = new Graduate();
        g.info();
    }
}
