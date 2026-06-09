package infosys;

import java.util.HashMap;
import java.util.List;

public class GroupingAnagrams {
	public static void main(String[] args) {
		String[] s= {"eat","tea","ate","nat","bat","tan"};
		HashMap<String,List<String>> map=new HashMap<>();
		
		for(String word:s) {
			int count[]=new int[26];
			for(char ch:word.toCharArray()) {
				count[ch-'a']++;
			}
		}
	}

}
