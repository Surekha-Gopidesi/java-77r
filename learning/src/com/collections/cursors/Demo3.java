package com.collections.cursors;

import java.util.ArrayList;
import java.util.ListIterator;

public class Demo3 {
	public static void main(String[] args) {
		ArrayList<String> a=new ArrayList<String>();
		a.add("Java");
		a.add("Python");
		a.add("JavaScript");
		a.add("DataScience");
		a.add("SQL");
//		
//		ListIterator<String> li=a.listIterator();
//		while(li.hasNext()) {
//			System.out.println(li.next());
//		}
		
		ListIterator<String> li=a.listIterator(a.size());
		while(li.hasPrevious()) {
			System.out.println(li.previous());
		
	}

}}
