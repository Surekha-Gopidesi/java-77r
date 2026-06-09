package com.collections.problemsolving;

import java.util.HashMap;

public class Frequency {
public static void main(String[] args) {
	HashMap<Integer, Integer> map=new HashMap<Integer, Integer>();
	int arr[]= {1,2,1,3,4,3,1,4};
	for(int i=0;i<arr.length;i++) {
		int count=0;
		for(int j=0;j<arr.length;j++) {
			if(arr[i]==arr[j]) {
				count ++;
			}
		}
		map.put(arr[i], count);
	}
	System.out.println(map);
}

}
