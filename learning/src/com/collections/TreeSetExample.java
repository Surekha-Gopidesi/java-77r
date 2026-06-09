package com.collections;
import java.util.*;
public class TreeSetExample {


    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);

        System.out.println("First : " + set.first());
        System.out.println("Last : " + set.last());
        System.out.println("Higher : " + set.higher(20));
        System.out.println("Lower : " + set.lower(30));
        System.out.println("ceiling(25) : " + set.ceiling(25));

        System.out.println("floor(25) : " + set.floor(25));

        System.out.println("pollFirst() : " + set.pollFirst());

        System.out.println("pollLast() : " + set.pollLast());
    }
}


