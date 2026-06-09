package dsa.arrays;

public class UnitMatrix {
	public static void main(String[] args) {
		int a[][]= {{1,0,0},{0,1,0},{0,1,1}};
		boolean flag=true;
		if(a.length==a[0].length) {
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[0].length;j++) {
				if(i!=j) {
					if(a[i][j]!=0) {
						flag=false;
						break;
					}
				}
				else {
					if(a[i][j]==1) {
						flag=true;
					}
				}
			}
		}
		System.out.println(flag?"unit matrix":"not a unit matrix");

	}
	
	else {
		System.out.println("Not a Square Matrix...");
	}

}}
