public class StackImplementationLL {

    class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node top = null;
    int size = 0;

    public void push(int data) {

        Node newNode = new Node(data);

        newNode.next = top;

        top = newNode;

        size++;

        System.out.println("Pushed " + data + " to stack");
    }

    public void pop() {

        if(top == null) {
            System.out.println("Stack Underflow");
        }
        else {
            System.out.println("Popped " + top.data + " from stack");

            top = top.next;

            size--;
        }
    }

    public void peek() {

        if(top == null) {
            System.out.println("Stack is empty");
        }
        else {
            System.out.println("Top element is: " + top.data);
        }
    }

    public void display() {

        if(top == null) {
            System.out.println("Stack is empty");
        }
        else {

            Node temp = top;

            while(temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }

            System.out.println();
        }
    }

    public static void main(String args[]) {

        StackImplementationLL stack = new StackImplementationLL();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.display();

        stack.peek();

        stack.pop();

        stack.display();
    }
}