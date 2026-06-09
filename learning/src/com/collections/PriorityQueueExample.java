package com.collections;

import java.util.PriorityQueue;

public class PriorityQueueExample {


	    public static void main(String[] args) {

	        PriorityQueue<Integer> pq = new PriorityQueue<>();
	        pq.add(40);
	        pq.add(10);
	        pq.add(30);
	        pq.add(20);
	        System.out.println("PriorityQueue: " + pq);
	        System.out.println("Peek Element: " + pq.peek());
	        System.out.println("Removed Element: " + pq.poll());
	        System.out.println("After Poll: " + pq);

	    }

	}


