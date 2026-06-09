package com.collections;

import java.util.LinkedHashSet;

public class LinkedHashSetExample {
    public static void main(String[] args) {

        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10);

        System.out.println("After Adding :" + set);
        System.out.println("Contains : " + set.contains(20));

        set.remove(30);
        System.out.println("After remove: " + set);
        System.out.println("Size : " + set.size());
        System.out.println("Is Empty : " + set.isEmpty());

        
        System.out.println("Using forEach Loop : ");
        for(Integer num : set) {
            System.out.println(num);
        }

    
        set.clear();
        System.out.println("After Clear : " + set);
    }
}
