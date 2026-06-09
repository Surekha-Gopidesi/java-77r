package infosys;

public class MaximumProductSubArray {

	public static void main(String[] args) {
		int arr[]= {2, 3, -2, 4};
		int maxProduct=arr[0];
		int minProduct=arr[0];
		int res=arr[0];
		for (int i = 1; i < arr.length; i++) {
			int temp=maxProduct;
			maxProduct=Math.max(arr[i],Math.max(maxProduct*arr[i], minProduct*arr[i]));
			minProduct=Math.min(arr[i],Math.min(temp*arr[i], minProduct*arr[i]) );
			res=Math.max(maxProduct, res);
			
		}
		System.out.println("Maximum sub Array :"+res);
		

	}

}
