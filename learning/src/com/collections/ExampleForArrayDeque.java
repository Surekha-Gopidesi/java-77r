package com.collections;

import java.util.ArrayDeque;

public class ExampleForArrayDeque {
	    public static void main(String[] args) {

	        ArrayDeque<Integer> d = new ArrayDeque<>();
	        d.add(10);
	        d.add(20);
	        d.add(30);

	        System.out.println(d);

	        d.addFirst(5);
	        d.addLast(40);

	        System.out.println(d);
	        
	        d.removeFirst();
	        d.removeLast();

	        System.out.println(d);

	        System.out.println(d.getFirst());
	        System.out.println(d.getLast());
	    }
	}

