package infosys;

public class BinarySearch {
	public static void main(String[] args) {
		int arr[]= {10,20,30,40,50};
		int target=50;
		int start=0;
		int end=arr.length-1;
		int index=-1;
		while(start<=end) {
			int mid=(start+end)/2;
			if(arr[mid]==target) {
				index=mid;
				break;
			}
			else if(arr[mid]<target) {
				start=mid+1;
			}
			else {
				end=mid-1;
			}
		}
		if(index!=-1) {
			System.out.println("Element Found at :"+index);
		}
		else {
			System.out.println("Element not found");
		}
	}

}
