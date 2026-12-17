package Stacks;

import java.util.Stack;

public class Main {
    static void main(String[] args) {
        System.out.println("STACK DEMO!!");
        Stack<Integer> s1 =new Stack<>();
        s1.push(10);
        s1.push(20);
        s1.push(30);
        s1.push(40);
        System.out.println(s1);
        System.out.println("Removed element "+s1.pop());
        System.out.println("Last element is:"+s1.peek());
        System.out.println("isEmpyty="+s1.isEmpty());
        System.out.println("Size of elements are:"+s1.size());
    }
}
