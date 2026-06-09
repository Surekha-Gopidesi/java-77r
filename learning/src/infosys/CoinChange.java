package infosys;

import java.util.Arrays;

public class CoinChange {
	public static void main(String[] args) {
    int coins[]= {1,2,7};
    int amount=14;
    int arr[]=new int[amount+1];
    Arrays.fill(arr,amount+1);
    arr[0]=0;
    for(int i=0;i<=amount;i++) {
    	for(int coin:coins) {
    		if(coin<=i) {
    			arr[i]=Math.min(arr[i],arr[i-coin]+1);
    		}
    	}
    }
    if(arr[amount]>amount) {
    	System.out.println(-1);
    }
    else {
    	System.out.println("maximun coins :"+arr[amount]);
    }
    
	
	
	}

}
