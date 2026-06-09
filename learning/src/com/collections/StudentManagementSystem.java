package com.collections;

import java.util.Hashtable;
import java.util.Scanner;

public class StudentManagementSystem {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		Hashtable<Integer, String> s=new Hashtable<Integer, String>();
		boolean flag=true;
		do {
			System.out.println("1. Add Student \n2.Search Student \n3.Update Student Details \n4.Remove Student \n5.Display All Students \n6.Check Student Availability \n7.Display Total Number of Students \n8.Exit Application");
		    System.out.println("Enter tour Choice...");
			int choice=sc.nextInt();
		
		    switch(choice) {
		    case 1:
		    	System.out.println("Enter id To add");
		    	int sId=sc.nextInt();
		    	System.out.println("Enter Name to add");
		    	String sname=sc.next();
		    	s.put(sId, sname);
		    	System.out.println("Data added Successfully..");
		        break;
		    case 2:
		    	System.out.println("Enter id to search..");
		    	int SearchId=sc.nextInt();
		    	if(s.containsKey(SearchId)) {
		    		System.out.println("Student Found");
		    		System.out.println("Student id :"+SearchId);
		    		System.out.println("Student Name :"+s.get(SearchId));
		    	}
		    	else {
		    		System.out.println("Student not found....");
		    	}
		    	break;
		    case 3:
		    	System.out.println("Enter id to update...  ");
		    	int updatedId=sc.nextInt();
		    	if(s.containsKey(updatedId)) {
		    		System.out.println("Enter name to update");
		    		String uname=sc.next();
		    		sc.nextLine();
		    		s.put(updatedId, uname);
		    		System.out.println("data Updated Successfully..");
		    	}
		    	else {
		    		System.out.println("Id is not available");
		    	}
		    	break;
		    case 4:
		    	System.out.println("\nEnter id to Remove...");
		    	int removeId=sc.nextInt();
		    	if(s.containsKey(removeId)) {
		    		s.remove(removeId);
		    		System.out.println("Data Removed Successfully ..");
		    	}
		    	else {
		    		System.out.println("No such Id present..");
		    	}
		      break;
		    case 5:
		    	System.out.println("All the Student Details ...");
		    	if(s.isEmpty()!=true) {
		    	for(Integer i:s.keySet()) {
		    		System.out.println("Student Id :"+i);
		    		System.out.println("Student Name :"+s.get(i));
		    	}}
		    	else {
		    		System.out.println("No students Found");
		    	}
		    	break;
		    case 6:
		    	System.out.println("Enter id to check .");
		    	int checkId=sc.nextInt();
		    	if(s.containsKey(checkId)) {
		    		System.out.println("Student exist..");
		    	}
		    	else {
		    		System.out.println("Student not found");
		    	}
		    	break;
		    case 7:
		    	System.out.println("Number of Students ");
		    	System.out.println(s.size());
		    	break;
		    case 8:
		    	System.out.println("Thank you for Choosing...");
		    	System.out.println("Exit");
		        System.exit(0);
		    	break;
		    default:
		    	System.out.println("Invalid Choice...");
		    	flag=false;
		    	
		    }
		
		
		
		}while(flag);
	}

}
