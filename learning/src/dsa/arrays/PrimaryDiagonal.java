package dsa.arrays;

public class PrimaryDiagonal {
 public static void main(String[] args) {

	int a[][]= {{1,0,0,0},{0,5,0,0},{0,0,9,0},{0,0,0,3}};
	if(a.length==a[0].length) {
		boolean flag=true;
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[0].length;j++) {
				if(i!=j) {
					if(a[i][j]!=0) {
						flag=false;
						break;
					}
				}
			}
		}
		System.out.println(flag?"Diagonal":"not a Diagonal");
	}
	else {
		System.out.println("Not a Square matrix..");
	}
	
}
}
