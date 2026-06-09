package com.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<Employee> e=new ArrayList<Employee>();
		LinkedList<Task> t=new LinkedList<Task>();
		Queue<SupportRequest> s=new LinkedList<>();
		
		
		do {
			System.out.println("1. Add Employee\r\n"
					+ "2. Display Employees\r\n"
					+ "3. Assign Task\r\n"
					+ "4. Display Tasks\r\n"
					+ "5. Add Support Request\r\n"
					+ "6. Process Support Request\r\n"
					+ "7. Highest Salary\r\n"
					+ "8. Increase Salary\r\n"
					+ "9. Exit\r\n"
					+ "");
			
			System.out.println("Enter Your Choice..");
			int choice =sc.nextInt();
			switch(choice) {
			case 1: {System.out.println("Adding Employee ");
			      e.add(new Employee(1, "Surekha", 30000.0));
			      System.out.println("Data Added Successfully..");
			       }
			break;
			case 2:{
				 System.out.println("All the Employees ");
				 System.out.println(e);
			      }break;
			case 3:{
				System.out.println("Assign Task..");
				t.add(new Task(100, "calculating", "Rekha"));
			}break;
			case 4:{
				System.out.println("Displaying tasks:");
				System.out.println(t);
			}break;
			case 5:{
				System.out.println("Add Support Request");
				s.add(new SupportRequest(10, "Sushma", "Not Working"));
				System.out.println("Request added successfully");
			}break;
			case 6:{
				System.out.println("Process support Request.");
			}break;
			case 7:{
				System.out.println("Highest salary");
			}break;
			case 8:{
				System.out.println("Increase salary");
				
			}break;
			case 9:{
				System.out.println("Exit...");
			}
			
			}
			
			
		}while(true);
		

	}

}
