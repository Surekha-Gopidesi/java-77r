package com.collections.problemsolving;

import java.util.HashMap;

public class FirstNonRepeating {
public static void main(String[] args) {
	HashMap<Character,Integer> map=new HashMap<Character, Integer>();
	String s="aabrccgbaa";
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		if(map.containsKey(ch)) {
			map.put(ch,map.get(ch)+1);
		}
		else {
			map.put(ch, 1);
		}
	}
	for(int i=0;i<s.length();i++) {
		if(map.get(s.charAt(i))==1){
			System.out.println(s.charAt(i));
			break;
			
		}
	}
}
}
