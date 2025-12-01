// Use ⁠ ArrayList ⁠ and ⁠ HashMap ⁠ to store and retrieve objects. Implement sorting with⁠ Comparator ⁠ and ⁠ Comparable ⁠. Traverse collections using ⁠ Iterator ⁠ and enhanced for loop.

import java.util.*;

class Student implements Comparable<Student> {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int compareTo(Student other) {
        return this.id - other.id;
    }

    public String toString() { return id + " - " + name; }
}

public class Q10 {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student(3, "Ravi"));
        list.add(new Student(1, "Arun"));
        list.add(new Student(2, "Kiran"));

        Collections.sort(list);

        System.out.println("Sorted Students:");
        for (Student s : list) System.out.println(s);

        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Apple");
        map.put(2, "Ball");
        map.put(3, "Cat");

        System.out.println("\nHashMap Values:");
        Iterator<Integer> it = map.keySet().iterator();
        while (it.hasNext()) {
            int key = it.next();
            System.out.println(key + " → " + map.get(key));
        }
    }
}
