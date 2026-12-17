class Box<T> {
    private T value;

    void setValue(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}

public class Problem2 {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>();
        intBox.setValue(42);
        System.out.println("Integer Box: " + intBox.getValue());

        Box<String> strBox = new Box<>();
        strBox.setValue("Hello Java");
        System.out.println("String Box: " + strBox.getValue());

        Box<Double> doubleBox = new Box<>();
        doubleBox.setValue(3.14159);
        System.out.println("Double Box: " + doubleBox.getValue());
    }
}
