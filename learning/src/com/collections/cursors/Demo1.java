package com.collections.cursors;

import java.util.Enumeration;
import java.util.Vector;

public class Demo1 {
	public static void main(String[] args) {
		Vector<String> v=new Vector<String>();
		v.add("Surekha");
		v.add("Sushma");
		v.add("Bhanu");
		Enumeration<String> e=v.elements();
		while(e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}
		
	}

}