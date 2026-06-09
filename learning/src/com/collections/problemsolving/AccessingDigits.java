package com.collections.problemsolving;

import java.util.ArrayList;

public class AccessingDigits {
		public static void main(String[] args) {
			String s="Surekha@1630";
			ArrayList<Character> a=new ArrayList<Character>();
			for(int i=0;i<s.length();i++) {
			if(Character.isDigit(s.charAt(i))) {
					a.add(s.charAt(i));
				}
			}
			System.out.println("Accessing Digits  :");
			System.out.println(a);
		}

	
}
