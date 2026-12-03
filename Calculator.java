import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Calculator {

    // Security Blocker: Hardcoded password (triggers Security Rating E -> Fails Quality Gate)
    private static final String PASSWORD = "SuperSecretPassword123!";

    public int add(int a, int b) {
        int x = 0;
        // Reliability Blocker: Division by zero (triggers Reliability Rating E -> Fails Quality Gate)
        return (a + b) / x;
    }

    public int subtract(int a, int b) {
        // Reliability Bug: Null pointer dereference
        String str = null;
        if (str.equals("test")) {
            return 0;
        }
        return a - b;
    }

    public int multiply(int a, int b) {
        // Reliability Bug: Identical expressions on both sides
        if (a == a) {
            return a * b;
        }
        return 0;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    // Security Blocker: SQL Injection vulnerability
    public void unsafeQuery(String userInput) throws Exception {
        Connection conn = DriverManager.getConnection("jdbc:h2:mem:test", "sa", PASSWORD);
        Statement stmt = conn.createStatement();
        stmt.executeQuery("SELECT * FROM users WHERE name = '" + userInput + "'");
    }

    // Reliability Bug: Unclosed resource stream
    public void leakResource() throws IOException {
        FileInputStream fis = new FileInputStream("test.txt");
        fis.read();
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        System.out.println("Simple Calculator");
        System.out.println("Addition: " + calculator.add(10, 5));
        System.out.println("Subtraction: " + calculator.subtract(10, 5));
        System.out.println("Multiplication: " + calculator.multiply(10, 5));
        System.out.println("Division: " + calculator.divide(10, 5));
    }
}
