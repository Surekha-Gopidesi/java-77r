package dsa.arrays;

public class ScalarMatrix {
	public static void main(String[] args) {
		
		int a[][]= {{2,0},{0,2},{3,4}};
		int d=10;
		boolean flag=true;
		if(a.length==a[0].length) {
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[0].length;j++) {
				if(i!=j) {
					if(a[i][j]!=0) {
						flag=false;
					}
				}
				else {
					if(a[i][j]==d) {
						flag=true;
					}
				}
			}
		}
		System.out.println(flag?"Unit matrix":"Not a Unit matrix");
	}else {
		System.out.println("Not a Square Matrix...");
	}
	}

}
