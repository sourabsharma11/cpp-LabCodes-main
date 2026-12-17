class Calculator<T extends Number> {
    private T num1;
    private T num2;

    Calculator(T num1, T num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    double add() {
        return num1.doubleValue() + num2.doubleValue();
    }

    double subtract() {
        return num1.doubleValue() - num2.doubleValue();
    }

    double multiply() {
        return num1.doubleValue() * num2.doubleValue();
    }

    void divide() {
        if (num2.doubleValue() == 0) {
            System.out.println("Division: Cannot divide by zero.");
        } else {
            System.out.println("Division: " + (num1.doubleValue() / num2.doubleValue()));
        }
    }

    void displayResults() {
        System.out.println("Addition: " + add());
        System.out.println("Subtraction: " + subtract());
        System.out.println("Multiplication: " + multiply());
        divide();
    }
}

public class Problem1 {
    public static void main(String[] args) {
        System.out.println("--- Integer Calculator ---");
        Calculator<Integer> intCalc = new Calculator<>(20, 5);
        intCalc.displayResults();

        System.out.println("\n--- Double Calculator (Zero Division) ---");
        Calculator<Double> doubleCalc = new Calculator<>(15.5, 0.0);
        doubleCalc.displayResults();
    }
}
