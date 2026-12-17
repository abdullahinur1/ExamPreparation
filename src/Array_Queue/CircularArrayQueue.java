package Array_Queue;


public class CircularArrayQueue<T> {

    private T[] queue;
    private int front;
    private int size;

    // Constructor
    @SuppressWarnings("unchecked")
    public CircularArrayQueue() {

        queue = (T[]) new Object[4];

        front = 0;
        size = 0;
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Check if queue is full
    public boolean isFull() {
        return size == queue.length;
    }

    // Return current size
    public int size() {
        return size;
    }

    // Return capacity
    public int getCapacity() {
        return queue.length;
    }

    // Return front index
    public int getFront() {
        return front;
    }

    // Calculate rear index
    public int getRear() {

        if (isEmpty()) {
            return -1;
        }

        return (front + size - 1) % queue.length;
    }

    // ENQUEUE
    public void enqueue(T element) {

        if (isFull()) {
            expandCapacity();
        }

        int rear = (front + size) % queue.length;

        queue[rear] = element;

        size++;

        System.out.println("Element added successfully!");
    }

    // DEQUEUE
    public T dequeue() {

        if (isEmpty()) {

            System.out.println("Queue is Empty!");

            return null;
        }

        T removedElement = queue[front];

        queue[front] = null;

        front = (front + 1) % queue.length;

        size--;

        if (size == 0) {
            front = 0;
        }

        return removedElement;
    }

    // DISPLAY ALL
    public void displayAll() {

        if (isEmpty()) {

            System.out.println("Queue is Empty!");

            return;
        }

        System.out.println("\n--- Queue Elements ---");

        for (int i = 0; i < size; i++) {

            int index = (front + i) % queue.length;

            System.out.println(queue[index]);
        }
    }

    // EXPAND CAPACITY
    @SuppressWarnings("unchecked")
    public void expandCapacity() {

        T[] newQueue =
                (T[]) new Object[queue.length * 2];

        for (int i = 0; i < size; i++) {

            int index = (front + i) % queue.length;

            newQueue[i] = queue[index];
        }

        queue = newQueue;

        front = 0;

        System.out.println(
                "Capacity expanded to: " + queue.length
        );
    }
}
