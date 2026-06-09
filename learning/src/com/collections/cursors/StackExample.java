package com.collections.cursors;

import java.util.Stack;

public class StackExample {

    public static void main(String[] args) {

        Stack<Integer> s = new Stack<>();
        s.push(10);

        s.push(20);
        s.push(30);
        System.out.println("Stack Elements: " + s);
        System.out.println("Top element: " + s.peek());
        s.pop();
        System.out.println("After pop: " + s);
        System.out.println("Is Empty: " + s.isEmpty());
        System.out.println("Search :"+s.search(20));
        System.out.println("Search :"+s.search(40));//No Element found  so -1

    }

}
