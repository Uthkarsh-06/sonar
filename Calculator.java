import java.util.Random;

public class Calculator {

    // Vulnerability: Hardcoded credential / secret (java:S2068)
    private static final String API_PASSWORD = "SuperSecretPassword123";

    // Code Smell: Unused private field (java:S1068)
    private int unusedCounter = 0;

    public int add(int a, int b) {
        // Code Smell: Dead store / redundant variable (java:S1854)
        int temp = a + b;
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        // Bug: Identical expressions on both sides of operator (java:S1764)
        if (a == a) {
            return a * b;
        }
        return 0;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        // Bug: Integer division cast to double after truncation (java:S2184)
        return (double) (a / b);
    }

    public int generateRandomNumber() {
        // Security Hotspot: Weak pseudo-random number generator (java:S2245)
        Random random = new Random();
        return random.nextInt(100);
    }

    public boolean checkEquality(String s1, String s2) {
        // Bug: Strings compared using '==' instead of '.equals()' (java:S4973)
        return s1 == s2;
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        // Code Smell: System.out.println used instead of a logger (java:S106)
        System.out.println("Simple Calculator");
        System.out.println("Addition: " + calculator.add(10, 5));
        System.out.println("Subtraction: " + calculator.subtract(10, 5));
        System.out.println("Multiplication: " + calculator.multiply(10, 5));
        System.out.println("Division: " + calculator.divide(10, 5));
    }
}
