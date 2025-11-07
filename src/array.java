import java.util.Arrays;
import java.util.EmptyStackException;

public class array<T> {
    // array size
    private static final int DEFAULT = 2;
    private int top;
    private T[] stack;

    // constructor
    public array() {
        this(DEFAULT);
    }

    public array(int initial) {
        top = 0;
        stack = (T[]) (new Object[initial]);
    }

    // push method
    public void push(T element) {
        if (size() == stack.length)
            expand();
        stack[top] = element;
        top++;
    }

    // expand
    private void expand() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }

    // pop method
    public T pop() {
        if (isEmpty())
            throw new EmptyStackException();
        top--;
        T out = stack[top];
        stack[top] = null;
        return out;
    }

    // peek method
    public T peek() {
        if (isEmpty())
            throw new EmptyStackException();
        return stack[top - 1];
    }

    // isEmpty
    public boolean isEmpty() {
        return top == 0;
    }

    // size
    public int size() {
        return top;
    }

    // display
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }
        System.out.println("Stack elements:");
        for (int i = 0; i < top; i++)
            System.out.println(stack[i] + " ");
        System.out.println();
    }

    // main method
    public static void main(String[] args) {
        array<Double> s1 = new array<>();
        s1.push(30.9);
        s1.push(44.8);
        s1.push(88.5);
        s1.push(99.6);

        s1.display();
        System.out.println("............................");

        Double out = s1.pop();
        System.out.println("Removed element: " + out);
        System.out.println("Top element now: " + s1.peek());
        System.out.println("Stack size: " + s1.size());
        System.out.println("Is stack empty? " + s1.isEmpty());
    }
}
