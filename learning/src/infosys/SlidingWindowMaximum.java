package infosys;

public class SlidingWindowMaximum {
	public static void main(String[] args) {
		 int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
		 int n=4;
		 for (int i = 0; i <= arr.length-n; i++) {
			 int max=arr[i];
			 for (int j = i; j < i+n; j++) {
				 if(arr[j]>max) {
					 max=arr[j];
				 }
				
			}
			 System.out.print(max+" ");
			
		}
	}

}
