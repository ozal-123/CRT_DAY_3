import java.util.Scanner;

public class singlyLinked_List {

    class Node {
        int data;
        Node next;

        public Node() {
            next = null;
        }
    }

    Node head = null;
    Scanner sc = new Scanner(System.in);

    // Append node
    public void append() {

        System.out.println("Enter data to append:");
        int data = sc.nextInt();

        Node newNode = new Node();
        newNode.data = data;

        if (head == null) {
            head = newNode;
        } else {

            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Data appended successfully");
    }

    // Add at beginning
    public void addbegin() {

        System.out.println("Enter data to insert at beginning:");
        int data = sc.nextInt();

        Node newNode = new Node();
        newNode.data = data;

        newNode.next = head;
        head = newNode;

        System.out.println("Node inserted at beginning");
    }

    // Add at middle
    public void addmiddle() {

        System.out.println("Enter data to insert at middle:");
        int data = sc.nextInt();

        Node newNode = new Node();
        newNode.data = data;

        if (head == null) {
            head = newNode;
        }

        else if (head.next == null) {
            head.next = newNode;
        }

        else {

            Node slow = head;
            Node fast = head;

            while (fast != null && fast.next != null) {

                fast = fast.next.next;

                if (fast != null) {
                    slow = slow.next;
                }
            }

            newNode.next = slow.next;
            slow.next = newNode;
        }

        System.out.println("Node inserted at middle");
    }

    // Add at end
    public void addend() {

        System.out.println("Enter data to insert at end:");
        int data = sc.nextInt();

        Node newNode = new Node();
        newNode.data = data;

        if (head == null) {
            head = newNode;
        }

        else {

            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Node inserted at end");
    }

    // Delete from end
    public void deleteend() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.next == null) {
            head = null;
        }

        else {

            Node temp = head;

            while (temp.next.next != null) {
                temp = temp.next;
            }

            temp.next = null;
        }

        System.out.println("Node deleted from end");
    }
    public void deletebegin() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        head = head.next;
        System.out.println("Node deleted from beginning");
    }
    // Display list
    public void display() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        singlyLinked_List list = new singlyLinked_List();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Append");
            System.out.println("2. Display");
            System.out.println("3. Add at Beginning");
            System.out.println("4. Add at End");
            System.out.println("5. Add at Middle");
            System.out.println("6. Delete from End");
            System.out.println("7. Delete from Beginning");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    list.append();
                    break;

                case 2:
                    list.display();
                    break;

                case 3:
                    list.addbegin();
                    break;

                case 4:
                    list.addend();
                    break;

                case 5:
                    list.addmiddle();
                    break;

                case 6:
                    list.deleteend();
                    break;

                case 7:
                    list.deletebegin();
                    break;

                case 8:
                    System.out.println("Program exited");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}