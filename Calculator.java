public class Calculator {
    private double a;
    private double b;
    private String operation;

    public Calculator(double a, double b, String operation) {
        this.a = a;
        this.b = b;
        this.operation = operation;
    }

    public double calculate() {
        switch (operation.toLowerCase()) {
            case "add":
            case "+":
                return a + b;
            case "sub":
            case "-":
                return a - b;
            case "mul":
            case "*":
                return a * b;
            case "div":
            case "/":
                if (b == 0) {
                    throw new ArithmeticException("Division by zero is not allowed.");
                }
                return a / b;
            default:
                throw new IllegalArgumentException("Invalid operation type.");
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator(10, 5, "add");
        System.out.println("Result: " + calc.calculate());
    }
}
