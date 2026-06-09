package infosys;

import java.util.HashMap;

public class CharacterFrequency {
	public static void main(String[] args) {
		String s="amcma";
		HashMap<Character,Integer> map=new HashMap<Character, Integer>();
		for (int i = 0; i < s.length(); i++) {
			if(map.containsKey(s.charAt(i))){
				map.put(s.charAt(i),map.get(s.charAt(i))+1);
			}
			else {
				map.put(s.charAt(i), 1);
			}	
		}
		for (int i = 0; i < s.length(); i++) {
			if(map.get(s.charAt(i))>1) {
				System.out.println(s.charAt(i));
				
			}
		}
	}

}
