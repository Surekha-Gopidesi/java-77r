package dsa;

public class NthUglyNumber {
	    public static boolean isUgly(int num) {
	        if (num <= 0) return false;

	        while (num % 2 == 0) {
	        	num /= 2;
	        }
	        while (num % 3 == 0) {
	        	num /= 3;
	        }
	        while (num % 5 == 0) {
	        	num /= 5;
	        }

	        return num == 1;
	    }

	    public static int nthUgly(int n) {
	        int count = 0;
	        int num = 1;
	        while (true) {
	            if (isUgly(num)) {
	                count++;
	                if (count == n) return num;
	            }
	            num++;
	        }
	    }
	    public static void main(String[] args) {
	        System.out.println(nthUgly(10));
	    }
	}

