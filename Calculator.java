import java.io.FileInputStream;
import java.io.IOException;
import java.util.Random;

public class Calculator {

    // 1. Vulnerability (java:S2068): Hardcoded password
    private static final String DB_PASSWORD = "AdminPassword123!";

    // 2. Vulnerability (java:S1313): Hardcoded IP address
    private static final String SERVER_IP = "192.168.1.50";

    // 3. Code Smell (java:S1068): Unused private field
    private int unusedField = 42;

    // 4. Code Smell (java:S1104): Public mutable field
    public String publicMutableVar = "test";

    public int add(int a, int b) {
        // 5. Code Smell (java:S1854): Dead store (unused local variable assignment)
        int unusedSum = a + b;
        // 6. Code Smell (java:S1481): Unused local variable
        int anotherUnused = 10;
        return a + b;
    }

    public int subtract(int a, int b) {
        // 7. Bug (java:S3923): All branches in conditional structure have identical implementation
        if (a > b) {
            return a - b;
        } else {
            return a - b;
        }
    }

    public int multiply(int a, int b) {
        // 8. Bug (java:S1764): Identical expressions on both sides of operator
        if (a == a) {
            return a * b;
        }
        return 0;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        // 9. Bug (java:S2184): Math operands cast after integer division
        return (double) (a / b);
    }

    public boolean compareStrings(String s1, String s2) {
        // 10. Bug (java:S4973): Strings compared using '==' instead of '.equals()'
        return s1 == s2;
    }

    public int getNullLength() {
        // 11. Bug (java:S2259): Null pointer dereference
        String text = null;
        return text.length();
    }

    public int getRandomNumber() {
        // 12. Security Hotspot (java:S2245): Weak pseudorandom number generator
        Random r = new Random();
        return r.nextInt(100);
    }

    public void readFile() {
        // 13. Bug (java:S2095): Unclosed resource (FileInputStream)
        try {
            FileInputStream fis = new FileInputStream("nonexistent.txt");
            fis.read();
        } catch (IOException e) {
            // 14. Code Smell (java:S108): Empty catch block
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        // 15. Code Smell (java:S106): Standard outputs should not be used directly
        System.out.println("Addition: " + calculator.add(10, 5));
        System.out.println("Subtraction: " + calculator.subtract(10, 5));
        System.out.println("Multiplication: " + calculator.multiply(10, 5));
        System.out.println("Division: " + calculator.divide(10, 5));
    }
}
