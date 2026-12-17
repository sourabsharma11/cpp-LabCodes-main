import java.util.ArrayList;

class Stack<T> {
    private ArrayList<T> items = new ArrayList<>();

    void push(T item) {
        items.add(item);
        System.out.println("Pushed: " + item);
    }

    T pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow: Cannot pop from an empty stack.");
            return null;
        }
        return items.remove(items.size() - 1);
    }

    T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return null;
        }
        return items.get(items.size() - 1);
    }

    boolean isEmpty() {
        return items.isEmpty();
    }
}

public class Problem4 {
    public static void main(String[] args) {
        Stack<Integer> intStack = new Stack<>();
        intStack.push(10);
        intStack.push(20);
        System.out.println("Top Integer: " + intStack.peek());
        System.out.println("Popped: " + intStack.pop());
        System.out.println("Popped: " + intStack.pop());
        intStack.pop();

        System.out.println();

        Stack<String> strStack = new Stack<>();
        strStack.push("Java");
        strStack.push("Python");
        System.out.println("Top String: " + strStack.peek());
        System.out.println("Popped: " + strStack.pop());
    }
}
