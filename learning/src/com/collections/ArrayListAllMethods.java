package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ArrayListAllMethods {
	
	    public static void main(String[] args) {

	        // create ArrayList
	        ArrayList<Integer> list = new ArrayList<>();

	        // add()
	        list.add(10);
	        list.add(20);
	        list.add(30);

	        // add(index, element)
	        list.add(1, 15);
	        System.out.println("List: " + list);

	        // get()
	        System.out.println("Element at index 2: " + list.get(2));

	        // set()
	        list.set(2, 25);
	        System.out.println("After set: " + list);

	        // remove()
	        list.remove(1);
	        System.out.println("After remove index: " + list);

	        // contains()
	        System.out.println("Contains 20 " + list.contains(20));

	        // size()
	        System.out.println("Size: " + list.size());

	        // isEmpty()
	        System.out.println("Is empty? " + list.isEmpty());

	        // addAll()
	        ArrayList<Integer> list2 = new ArrayList<>();
	        list2.add(100);
	        list2.add(200);

	        list.addAll(list2);
	        System.out.println("After addAll: " + list);

	        // removeAll()
	        list.removeAll(list2);
	        System.out.println("After removeAll: " + list);

	        // retainAll()
	        list.add(100);
	        list.add(200);
	        list.retainAll(list2);
	        System.out.println("After retainAll: " + list);

	        // clear()
	        list.clear();
	        System.out.println("After clear: " + list);

	        // add again
	        list.add(5);
	        list.add(2);
	        list.add(8);

	        // sort()
	        Collections.sort(list);
	        System.out.println("Sorted: " + list);

	        // indexOf()
	        System.out.println("Index of 5: " + list.indexOf(5));

	        // subList()
	        System.out.println("Sublist: " + list.subList(0, 2));

	        // clone()
	        ArrayList<Integer> copy = (ArrayList<Integer>) list.clone();
	        System.out.println("Cloned list: " + copy);

	        // forEach()
	        System.out.print("Using forEach: ");
	        list.forEach(x -> System.out.print(x + " "));
	        System.out.println();

	        // removeIf()
	        list.removeIf(x -> x > 5);
	        System.out.println("After removeIf: " + list);

	        // iterator()
	        System.out.print("Iterator: ");
	        Iterator<Integer> it = list.iterator();
	        while(it.hasNext()) {
	            System.out.print(it.next() + " ");
	        }
	        System.out.println();
	    }
	}


