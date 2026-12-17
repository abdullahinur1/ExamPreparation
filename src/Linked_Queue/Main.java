package Linked_Queue;

public class Main {
    static void main() {
//        Node <String>node=new Node<>("Ali");
//        node.display();

        Linked_Queue <String> q=new Linked_Queue<String>();

        q.enQueue("Abdul");
        q.enQueue("Abdalla");
        q.enQueue("Mohamed");
        q.display();
        System.out.println("First Element is:"+ q.first());
        System.out.println(" Before Dequeue Queue size is:" + q.size());
        q.dequeue();
        System.out.println(" After Dequeue Queue size is:" + q.size());
        System.out.println("First Element is:"+ q.first());
        q.dequeue();
        System.out.println(" another Dequeue made Queue size is:" + q.size());
        System.out.println("First Elemen]t is:"+ q.first());
        q.display();











    }
}
