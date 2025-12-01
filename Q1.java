// Create a class with private data members and parameterized constructors. Implement getter/setter methods and demonstrate object creation. Show use of ⁠ this ⁠ keyword.
class Person {
    private String name;
    private int age;

    // Parameterized constructor using 'this'
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters
    public String getName() { return this.name; }
    public int getAge() { return this.age; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }

    void display() {
        System.out.println("Name: " + this.name + ", Age: " + this.age);
    }
}

public class Q1 {
    public static void main(String[] args) {
        Person p = new Person("Paras", 20);
        p.display();

        p.setName("Rahul");
        p.setAge(22);

        p.display();
    }
}
