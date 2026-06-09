package com.Strings;

public class Occurances {

	    public static void main(String[] args) {
	     String s="aaabbaac";
	      for(int i=0;i<s.length();i++){
	          boolean visit=false;
	          int count=0;
	          for(int k=0;k<i;k++){
	              if(s.charAt(i)==s.charAt(k)) {
	              visit=true;
	              break;
	              }
	              
	          }
	          if(visit){
	              continue;
	          }
	          for(int j=i;j<s.length();j++){
	              if(s.charAt(i)==s.charAt(j)){
	                  count++;
	              }
	          }
	          System.out.println(s.charAt(i)+" -  "+count);
	      }
	      
	    }
	}

