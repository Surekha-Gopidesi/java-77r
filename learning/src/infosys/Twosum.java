package infosys;

import java.util.HashMap;

public class Twosum {
	public static void main(String[] args) {
		int arr[]= {1,5,3,1,7,7,4};
		HashMap<Integer, Integer> map=new HashMap<Integer, Integer>();
		int target=8;
		for(int i=0;i<arr.length;i++) {
			int diff=target-arr[i];
			if(map.containsKey(diff)) {
				System.out.println(map.get(diff)+" "+i);
				break;
			
			}
			map.put(arr[i],i);
		}	
	}

}
