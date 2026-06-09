package dsa.strings;

public class LongestCommonPrefix {

	public static void main(String[] args) {
		String arr[]= {"flower","floor","flag","flow","flex"};
		String prefix="";
		
			String shortest=arr[0];
			for(int i=0;i<arr.length;i++) {
				if(arr[i].length()<shortest.length()) {
					shortest=arr[i];
				}
			}
		
		for(int i=0;i<shortest.length();i++) {
			int count=0;
			for(int j=0;j<arr.length;j++) {
				if(shortest.charAt(i)==arr[j].charAt(i)) {
					count++;
				}
			}
			if(count==arr.length) {
				prefix+=shortest.charAt(i);
			}
			else {
				break;
			}
			
		}
		System.out.println(prefix);
	}

}
