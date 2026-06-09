package infosys;

import java.util.HashMap;

public class FindDuplicates {
	public static void main(String[] args) {
		HashMap<Integer,Integer> map=new HashMap<Integer, Integer>();
		int arr[]= {1,2,1,3,2,4,4,3,1,0,5,9};
		for (int i = 0; i < arr.length; i++) {
			if(map.containsKey(arr[i])) {
				map.put(arr[i], map.get(arr[i])+1);
			}
			else {
				map.put(arr[i],1);
			}	
		}
		for(Integer  i:map.keySet()) {
			if(map.get(i)>1) {
				System.out.println(i);
			}
			
		}
	}

}
