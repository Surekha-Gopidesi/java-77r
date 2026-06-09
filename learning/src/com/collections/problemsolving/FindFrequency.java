package com.collections.problemsolving;

import java.util.ArrayList;

public class FindFrequency {
	    public static void main(String[] args) {

	        ArrayList<Integer> list = new ArrayList<>();
	        list.add(10);
	        list.add(20);
	        list.add(10);
	        list.add(30);
	        list.add(20);
	        list.add(10);
	        for(int i = 0; i < list.size(); i++) {
	            int count = 0;
	            boolean visited = false;
	            for(int k = 0; k < i; k++) {
	                if(list.get(i).equals(list.get(k))) {
	                    visited = true;
	                    break;
	                }
	            }
	            if(visited) {
	                continue;
	            }
	            for(int j = 0; j < list.size(); j++) {

	                if(list.get(i).equals(list.get(j))) {
	                    count++;
	                }
	            }

	            System.out.println(list.get(i) + ":"+ count);
	        }
	    }
	
}
