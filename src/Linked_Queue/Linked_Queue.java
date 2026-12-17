package Linked_Queue;

public class Linked_Queue<T> {

    private Node<T> head, tail;
    private int count;

    Linked_Queue() {
        head = null;
        tail = null;
        count = 0;
    }


    //enqueue

    public void enQueue(T data) {
        Node<T> newNode = new Node<T>(data);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        }
        tail.setNext(newNode);
        tail = newNode;
        count++;
    }

    //Dequeue
    public T dequeue() {
        T removed_Element = head.getData();
        if (isEmpty()) {
            System.out.println("Queue is Empty!!");
        } else {

            head = head.getNext();
            if (isEmpty())
                tail=null;

        }
        count--;
        return removed_Element;
    }

    //size
    public int size() {
        return count;
    }


    //isEmpty
    public boolean isEmpty() {
        return count == 0;
    }

    //first
    public T first() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return null;
        }
        return head.getData();
    }


    public void display() {
        if (isEmpty())
            System.out.println("Queue is Empty");
        else {
            Node<T> current = head;
            while (current != null) {
                System.out.println(current.getData());
                current = current.getNext();
            }

        }

    }
}
