package com.collections.problemsolving;

import java.util.ArrayList;

public class ReverseOfElement {
	public static void main(String[] args) {
		ArrayList<Integer> a=new ArrayList<Integer>();
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		System.out.println("Normal :"+a);
		ArrayList<Integer> b=new ArrayList<Integer>();
		for(int i=a.size()-1;i>=0;i--) {
			b.add(a.get(i));
		}
		System.out.println("Reversed :"+b);
	}

}
