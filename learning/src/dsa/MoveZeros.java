package dsa;

import java.util.Arrays;

public class MoveZeros {
	public static void main(String[] args) {
		int arr[]= {2,4,0,5,0,1};
		int i=0;
		for(int j=0;j<arr.length;j++) {
			if(arr[j]!=0) {
				int temp=arr[j];
				arr[j]=arr[i];
				arr[i]=temp;
				i++;
			}
		}
		System.out.println(Arrays.toString(arr));
	}

}
