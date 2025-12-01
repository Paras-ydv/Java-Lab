// ⁠Write a program demonstrating method overloading with different parameters. Use ⁠static ⁠variables and methods to track object count.

class Calculator {
    static int count = 0;

    Calculator() { count++; }

    public int add(int a, int b) { return a + b; }
    public double add(double a, double b) { return a + b; }
    public int add(int a, int b, int c) { return a + b + c; }

    static void showCount() {
        System.out.println("Objects created: " + count);
    }
}

public class Q2 {
    public static void main(String[] args) {
        Calculator c1 = new Calculator();
        Calculator c2 = new Calculator();

        System.out.println(c1.add(2, 3));
        System.out.println(c1.add(2.5, 3.5));
        System.out.println(c1.add(1, 2, 3));

        Calculator.showCount();
    }
}