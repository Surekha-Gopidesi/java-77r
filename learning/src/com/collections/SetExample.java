package com.collections;

import java.util.HashSet;
import java.util.Set;

public class SetExample {
    public static void main(String[] args) {

        Set<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10); 

        System.out.println("Set Elements : " + set);
        System.out.println("Contains 20 : " + set.contains(20));
        set.remove(30);
        System.out.println("After Remove : " + set);
        System.out.println("Size : " + set.size());

        System.out.println("Empty : " + set.isEmpty());

        System.out.println("Using  forEach Loop : ");
        for(Integer num : set) {
            System.out.println(num);
        }
        set.clear();
        System.out.println("After Clear : " + set);
    }
}
