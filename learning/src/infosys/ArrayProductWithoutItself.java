package infosys;

import java.util.Arrays;
public class ArrayProductWithoutItself {
	public static void main(String[] args) {
		int arr1[]= {1,2,3,4};
		int arr2[]=new int[arr1.length];
		int left=1;
		for(int i=0;i<arr1.length;i++) {
			arr2[i]=left;
			left=left*arr1[i];
		}
		int right=1;
		for(int j=arr1.length-1;j>=0;j--) {
			 arr2[j]=arr2[j]*right;
			 right=right*arr1[j];
		}
		for(int a:arr2) {
			System.out.print(a+" ");
		}
		
	}
}
