package com.collections.cursors;

import java.util.ArrayList;
import java.util.Iterator;

public class Demo2 {
	public static void main(String[] args) {
		ArrayList<Integer> a=new ArrayList<>();
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		a.add(50);
		Iterator it=a.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}

}
