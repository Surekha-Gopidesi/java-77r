package dsa.arrays;

import java.util.Arrays;

public class Multiplication {
	public static void main(String[] args) {
		
	
	int a[][]= {{1,2},{3,4}};
	int b[][]= {{5,6},{7,8}};
	int rowA=a.length;
	int colA=a[0].length;
	int rowB=b.length;
	int colB=b[0].length;
	int c[][]=new int[a.length][a[0].length];
	
	if(rowB==colA) {
		for(int i=0;i<rowA;i++) {
			for(int j=0;j<colB;j++) {
				for(int k=0;k<colA;k++) {
					c[i][j]+=a[i][k]*b[k][j];
				}
			}
		}
	}
	else {
		System.out.println("Matrix Multiplication is not possible...");
	}
	System.out.println("After Multiply :");
	System.out.println(Arrays.deepToString(c));

	
}}
