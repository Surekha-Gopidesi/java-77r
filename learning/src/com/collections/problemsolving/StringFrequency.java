package com.collections.problemsolving;

import java.util.HashMap;

public class StringFrequency {
	public static void main(String[] args) {
		HashMap<Character, Integer> map=new HashMap<Character, Integer>();
		String s="amma";
		for(int i=0;i<s.length();i++) {
			int count=0;
			for(int j=0;j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j)) {
					count++;
				}
			}
		  map.put(s.charAt(i),count);
		}
		System.out.println(map);
	}

}
