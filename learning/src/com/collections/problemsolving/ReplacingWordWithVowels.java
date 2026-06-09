package com.collections.problemsolving;

import java.util.ArrayList;

public class ReplacingWordWithVowels {
	public static void main(String[] args) {
		String s="Surekha";
		ArrayList<String> a=new ArrayList<String>();
		for(int i=0;i<s.length();i++) {
			Character ch=s.charAt(i);
			if(ch=='a'||ch=='A'||ch=='E'||ch=='e'||ch=='i'||ch=='I'
					||ch=='o'||ch=='O'||ch=='u'||ch=='U') {
				a.add("rekha");
				
			}
			else {
				a.add(ch+"");
			}
		}
		System.out.println("After Replacing with Vowels :");
		System.out.println(a);
	}

}
