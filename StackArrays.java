package stackassigment;
import java.util.Arrays;
import java.util.EmptyStackException;

public class StackArrays {
    private int top; // index of the top element
    private String[] stack; // array to store strings
    private static final int DEF_SIZE = 2; // default array size

    // Constructor with user size
    public StackArrays(int userSize) {
        this.top = 0;
        this.stack = new String[userSize];
    }

    // Default constructor
    public StackArrays() {
        this(DEF_SIZE);
    }

    // Helper methods
    private int lengthArray() {
        return stack.length;
    }

    private void expandCapacity() {
        stack = Arrays.copyOf(stack, lengthArray() * 2);
    }

    // Stack operations

    // 1. Size → number of items in stack
    public int size() {
        return top;
    }

    // 2. isEmpty → true if no elements in stack
    public boolean isEmpty() {
        return top == 0;
    }

    // 3. Push → add string on top of stack
    public void push(String item) {
        if (stack.length == size()) {
            expandCapacity();
        }
        stack[top] = item;
        top++;
    }

    // 4. Pop → remove top string from stack
    public String pop() throws EmptyStackException {
        if (isEmpty())
            throw new EmptyStackException();

        top--;
        String deleted = stack[top];
        stack[top] = null;
        return deleted;
    }

    // 5. Peek → see the top element without removing it
    public String peek() throws EmptyStackException {
        if (isEmpty())
            throw new EmptyStackException();
        return stack[top - 1];
    }
    //Isempty
    public boolean isempty(){
        return top==0;
    }
    // 1. print stack items
    public void printItems() {
        if (isEmpty()) {
            System.out.printf("[]\n");
            return;
        }
        System.out.print('[');
        for (int i = 0; i < size(); i++) {
            System.out.print(stack[i]);
            if (i < size() - 1)
                System.out.print(", ");
        }
        System.out.println(']');
    }


}
