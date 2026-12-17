import java.util.ArrayList;

public class Problem7 {
    public static void main(String[] args) {
        int primitiveNum = 50;
        Integer boxedNum = primitiveNum;
        int unboxedNum = boxedNum;
        System.out.println("Primitive: " + primitiveNum + " | Boxed: " + boxedNum + " | Unboxed: " + unboxedNum);

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        double average = (double) sum / numbers.size();

        System.out.println("ArrayList: " + numbers);
        System.out.println("Sum: " + sum + " | Average: " + average);

        int parsedInt = Integer.parseInt("123");
        double parsedDouble = Double.parseDouble("45.67");
        String numString = Integer.toString(789);

        System.out.println("Parsed int: " + parsedInt);
        System.out.println("Parsed double: " + parsedDouble);
        System.out.println("Converted String: " + numString);
    }
}
