class Stack {
    int arr[];
    int top;
    int size;

  
    Stack(int size) {
        this.size = size;
        arr = new int[size];
        top = -1;
    }

    void push(int value) {
        if (top == size - 1) {
            System.out.println("Stack Overflow!");
            return;
        }

        top++;
        arr[top] = value;
        System.out.println(value + " pushed into stack");
    }

    
    void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow!");
            return;
        }

        System.out.println(arr[top] + " popped from stack");
        top--;
    }

    
    void peek() {
        if (top == -1) {
            System.out.println("Stack is Empty!");
            return;
        }

        System.out.println("Top element: " + arr[top]);
    }

    
    boolean isEmpty() {
        return top == -1;
    }

    
    boolean isFull() {
        return top == size - 1;
    }

    
    void display() {
        if (top == -1) {
            System.out.println("Stack is Empty!");
            return;
        }

        System.out.println("Stack elements:");

        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }
}


public class StackUsingArray {
    public static void main(String[] args) {

        Stack s = new Stack(5);

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);

        s.display();

        s.peek();

        s.pop();

        s.display();

        System.out.println("Is Empty: " + s.isEmpty());
        System.out.println("Is Full: " + s.isFull());
    }
}
