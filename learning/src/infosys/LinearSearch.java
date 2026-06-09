package infosys;

public class LinearSearch {
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int index=-1;
		int target=3;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==target) {
				index=i;
				break;
			}
		}
			if(index!=-1) {
				System.out.println("Search Element found :"+index);
			}
			else {
				System.out.println("Not found");
			}
			
		}
		
	}

