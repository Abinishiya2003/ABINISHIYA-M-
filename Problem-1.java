class Calculator {
    public double calculate(double a, double b, String op) {
        switch (op.toLowerCase()) {
            case "add":
                return a + b;
            case "sub":
                return a - b;
            case "mul":
                return a * b;
            case "div":
                if (b == 0) {
                    System.out.println("Cannot divide by zero");
                    return 0;
                }
                return a / b;
            default:
                System.out.println("Invalid Operation");
                return 0;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.calculate(10, 5, "add"));
    }
}