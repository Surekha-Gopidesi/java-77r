package com.collections;

import java.util.Deque;
import java.util.LinkedList;
public class ExampleForLinkedlist {
	public static void main(String[] args) {
		Deque<Integer> d=new LinkedList();
		d.add(10);
		d.add(20);
		d.addFirst(40);
		d.addLast(5);
		d.add(50);
		d.addFirst(12);
		d.addLast(17);
		d.add(100);
		System.out.println(d);
		System.out.println("First Removing Element :"+d.removeFirst());
		System.out.println(d);
     	System.out.println("Removing Element using RemoveLast :"+d.removeLast());
    	System.out.println(d);
     	System.out.println("Remove :"+d.remove()); 
    	System.out.println(d);
 
        System.out.println("Peak Element "+d.peek());
    	System.out.println(d);
        System.out.println("Removal Element using poll :"+d.poll());
    	System.out.println(d);
        System.out.println("Removal Element Using pollFirst :"+d.pollFirst());
        
		System.out.println(d);
		System.out.println("Removal Element Using pollLast :"+d.pollLast());
	        
		System.out.println(d);
    	d.clear();//Remove all values 
    	System.out.println("After clear :"+d);
    	System.out.println("isEmpty :"+d.isEmpty());		
	}

}
