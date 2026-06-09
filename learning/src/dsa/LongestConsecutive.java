package dsa;

import java.util.Arrays;

public class LongestConsecutive {
	    public static int longestConsecutive(int[] arr) {

	        Arrays.sort(arr);
	        int max = 1;
	        int count = 1;
	        for (int i = 1; i < arr.length; i++) {
	            if (arr[i] == arr[i - 1] + 1) {
	                count++;
	            } 
	            else if (arr[i] != arr[i - 1]) {
	                count = 1;
	            }
	            max = Math.max(max, count);
	        }

	        return max;
	    }
	    public static void main(String[] args) {
	        int[] arr = {100, 4, 200, 1, 3, 2};
	        System.out.println(longestConsecutive(arr)); 
	    }
	}

