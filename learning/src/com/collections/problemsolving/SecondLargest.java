package com.collections.problemsolving;

import java.util.ArrayList;

public class SecondLargest {

	    public static void main(String[] args) {

	        ArrayList<Integer> list = new ArrayList<>();

	        list.add(10);
	        list.add(40);
	        list.add(20);
	        list.add(50);
	        list.add(30);

	        int largest = Integer.MIN_VALUE;
	        int secondLargest = Integer.MIN_VALUE;
	        for(int num : list) {
	            if(num > largest) {
	                secondLargest = largest;
	                largest = num;
	            }

	            else if(num > secondLargest && num != largest) {
	                secondLargest = num;
	            }
	        }
            System.out.println("First Largest Element :"+largest);
	        System.out.println("Second Largest Element : " + secondLargest);
	    }
}
