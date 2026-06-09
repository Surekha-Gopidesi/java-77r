package com.collections.problemsolving;
import java.util.HashMap;

public class AnagramCheck {
public static void main(String[] args) {
	String s1="eat";
	String s2="ate";
	HashMap<Character,Integer> map=new HashMap<Character,Integer>();
	if(s1.length()!=s2.length()) {
		System.out.println(" Not Anagram");
		return;
	
	}
	for (int i = 0; i <s1.length(); i++) {
		char ch1=s1.charAt(i);
		if(map.containsKey(ch1)) {
			map.put(ch1,map.get(ch1)+1);
		}
		else {
			map.put(ch1,1);
		}
	}
	for (int i = 0; i <s2.length(); i++) {
		char ch2=s2.charAt(i);
		if(map.containsKey(ch2)) {
			map.put(ch2,map.get(ch2)-1);
		}
		else {
			System.out.println("Not Anagram");
			return;
		}
	}
	for(Integer value :map.values()) {
		if(value!=0) {
			System.out.println("Not an Anagram");
			return;
		}
	}
	System.out.println("Anagram");	
}
}
