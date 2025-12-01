// Create an abstract class with abstract and concrete methods. Implement interfaces with default and static methods. Show polymorphism via interface reference variables.

abstract class Animal {
    abstract void sound();
    void sleep() { System.out.println("Animal Sleeping"); }
}

interface Pet {
    default void play() { System.out.println("Pet is Playing"); }
    static void rule() { System.out.println("Pets must be cared for!"); }
}

class Dog extends Animal implements Pet {
    public void sound() { System.out.println("Dog Barks"); }
}

public class Q4 {
    public static void main(String[] args) {
        Animal a = new Dog(); // Polymorphism
        a.sound();
        a.sleep();

        Pet p = new Dog();
        p.play();
        Pet.rule();
    }
}
