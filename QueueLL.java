public class QueueLL {

    class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    Node front;
    Node rear;
    int size;

    QueueLL(){

        front=null;
        rear=null;
        size=0;
    }


    public void enqueue(int data){

        Node newNode=new Node(data);

        if(rear==null){

            front=rear=newNode;
        }
        else{

            rear.next=newNode;
            rear=newNode;
        }

        size++;

        System.out.println(data+" inserted");
    }


    public void dequeue(){

        if(front==null){

            System.out.println("Queue empty");
        }
        else{

            System.out.println(front.data+" deleted");

            front=front.next;

            if(front==null){
                rear=null;
            }

            size--;
        }
    }


    public void peek(){

        if(front==null){

            System.out.println("Queue empty");
        }
        else{

            System.out.println("Peek: "+front.data);
        }
    }


    public void display(){

        if(front==null){

            System.out.println("Queue empty");
            return;
        }

        Node temp=front;

        while(temp!=null){

            System.out.print(temp.data+" ");

            temp=temp.next;
        }

        System.out.println();
    }


    public static void main(String args[]){

        QueueLL queue=new QueueLL();

        queue.enqueue(10);

        queue.enqueue(20);

        queue.enqueue(30);

        queue.display();

        queue.dequeue();

        queue.peek();

        queue.display();
    }
}