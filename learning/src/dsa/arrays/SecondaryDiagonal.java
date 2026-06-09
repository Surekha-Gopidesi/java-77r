package dsa.arrays;

public class SecondaryDiagonal {

	public static void main(String[] args) {
		int a[][]= {{1,2,3},{1,2,3},{1,2,3}};
		boolean flag=true;
		if(a.length==a[0].length) {
			for(int i=0;i<a.length;i++) {
				for(int j=0;j<a.length;j++){
					if(i+j!=a.length) {
						if(a[i][j]!=0) {
							flag=false;
							break;
						}
					}
					
				}
			}
			System.out.println(flag?"secondary Diagonal":"not a Secondary diagonal");
		}
		else {
			System.out.println("Not a Square Matrix");
		}

	}

}
