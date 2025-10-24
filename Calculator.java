/**
 * A simple Calculator class to demonstrate a basic Java project.
 */
public class Calculator {

    // Method to add two numbers
    public int add(int a, int b) {
        return a + b;
    }

    // Method to subtract two numbers
    public int subtract(int a, int b) {
        return a - b;
    }

    // Method to multiply two numbers
    public int multiply(int a, int b) {
        return a * b;
    }

    // Method to divide two numbers
    public double divide(double a, double b) {
        if (b == 0) {
            // Handle division by zero
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }

    // Main method to test our calculator
    public static void main(String[] args) {
        Calculator myCalc = new Calculator();

        System.out.println("Simple Java Calculator");

        int sum = myCalc.add(10, 5);
        System.out.println("10 + 5 = " + sum);

        int difference = myCalc.subtract(20, 8);
        System.out.println("20 - 8 = " + difference);

        int product = myCalc.multiply(7, 3);
        System.out.println("7 * 3 = " + product);

        double quotient = myCalc.divide(10, 4);
        System.out.println("10 / 4 = " + quotient);
    }
}