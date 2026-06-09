package com.collections.cursors;

import java.util.ArrayList;
import java.util.ListIterator;
import java.util.*;

public class Demo4 {
    public static void main(String[] args) {

        // Create list of words
        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("Java");
        list.add("C++");

      
        ListIterator<String> li = list.listIterator();

        while (li.hasNext()) {
            String word = li.next();

            if (word.equals("Java")) {
                li.set("Advanced Java"); 
            }
        }

       
        System.out.println(list);
    }
}
	
	
	


