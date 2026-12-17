class Calculator {
    void calculate(int a, int b) {
        System.out.println("calculate(int, int): " + (a + b));
    }

    void calculate(double a, double b) {
        System.out.println("calculate(double, double): " + (a + b));
    }

    void calculate(long a, long b) {
        System.out.println("calculate(long, long): " + (a + b));
    }

    void calculate(int a, double b) {
        System.out.println("calculate(int, double): " + (a + b));
    }
}

public class Problem02 {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.calculate(10L, 20L);
        calc.calculate(10, 20.5f);
        calc.calculate(10, 20);
        calc.calculate(10.5f, 20.5f);
        calc.calculate(10L, 20.5);
    }
}
