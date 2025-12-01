// ⁠Implement try-catch-finally for multiple exception types. Write a user-defined exception (e.g., invalid age or marks). Demonstrate exception chaining.

class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}

public class Q6 {
    public static void check(int age) throws InvalidAgeException {
        if (age < 18)
            throw new InvalidAgeException("Age must be 18+");
    }

    public static void main(String[] args) {
        try {
            check(15);
        } 
        catch (InvalidAgeException e) {
            System.out.println("Caught: " + e.getMessage());

            Exception chained = new Exception("Chained Exception", e);
            System.out.println("Cause: " + chained.getCause());
        } 
        finally {
            System.out.println("Finally block executed.");
        }
    }
}
