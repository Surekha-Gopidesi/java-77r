package dsa.arrays;

import java.util.Arrays;

public class TransposMatrix {

	public static void main(String[] args) {
		int a[][]= {{1,2},{3,4}};
		int b[][]= new int[a.length][a[0].length];
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[0].length;j++) {
				 b[i][j]=a[j][i];
			}
		}
         System.out.println(Arrays.deepToString(b));
	}

}
