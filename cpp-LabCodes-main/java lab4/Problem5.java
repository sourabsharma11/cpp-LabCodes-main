class Box<T> {
    private T value;

    Box(T value) {
        this.value = value;
    }

    void setValue(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}

public class Problem5 {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>(100);
        System.out.println("Integer Box: " + intBox.getValue());
        intBox.setValue(250);
        System.out.println("Updated Integer Box: " + intBox.getValue());

        Box<String> strBox = new Box<>("Java Generics");
        System.out.println("String Box: " + strBox.getValue());

        Box<Double> doubleBox = new Box<>(99.95);
        System.out.println("Double Box: " + doubleBox.getValue());
    }
}
