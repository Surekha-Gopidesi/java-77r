package infosys;

public class Kadane {
	public static void main(String[] args) {
		int arr[]= {-2, 1, -3, 4, -1, 2, 1, -5, 4};
	     int current_sum=arr[0];
	     int max_sum=arr[0];
	     for (int i = 1; i < arr.length; i++) {
			current_sum=Math.max(arr[i], current_sum+arr[i]);
			max_sum=Math.max(max_sum,current_sum);
		}
	     System.out.println("Maximum Sub arraySum :"+max_sum);
	}

}
