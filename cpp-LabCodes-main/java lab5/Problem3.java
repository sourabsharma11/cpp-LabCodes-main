public class Problem3 {
    public static <T extends Comparable<T>> T findMax(T a, T b, T c) {
        T max = a;
        if (b.compareTo(max) > 0) {
            max = b;
        }
        if (c.compareTo(max) > 0) {
            max = c;
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println("Max Integer: " + findMax(12, 45, 29));
        System.out.println("Max Double: " + findMax(18.75, 42.10, 31.50));
        System.out.println("Max String: " + findMax("Mango", "Zebra", "Apple"));
    }
}
