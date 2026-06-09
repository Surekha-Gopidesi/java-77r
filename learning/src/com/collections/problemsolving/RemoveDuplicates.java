package com.collections.problemsolving;

import java.util.ArrayList;

public class RemoveDuplicates {
	public static void main(String[] args) {
		String s="Surekha";
		ArrayList<Character> a=new ArrayList<Character>();
		for(int i=0;i<s.length();i++) {
			if(!(a.contains(s.charAt(i)))) {
				a.add(s.charAt(i));
			}
		}
		System.out.println("After removing Duplicates :");
		System.out.println(a);
	}

}
