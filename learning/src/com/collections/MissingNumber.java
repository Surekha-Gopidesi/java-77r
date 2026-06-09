package com.collections;

import java.util.Arrays;
import java.util.List;

public class MissingNumber {

	public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 5, 6);
        int n=list.size();
        int expectedSum=n*(n+1)/2;
        int sum=0;
        for(int i=0;i<list.size()-1;i++) {
        	sum+=list.get(i);
        }
  
        int missing_num=expectedSum-sum;
        System.out.println("The Missing Number :"+missing_num);

	}

}
