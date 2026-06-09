package com.collections;

import java.util.Hashtable;
import java.util.Map;
import java.util.Scanner;

public class ExampleOnhashtable{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Hashtable<Integer, String> s = new Hashtable<>();
        while (true) {

            System.out.println("========= STUDENT MANAGEMENT SYSTEM =========");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Check Student Exists");
            System.out.println("7. Total Students");
            System.out.println("8. Exit");
            System.out.print("Enter Your Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

              
                case 1:

                    System.out.print("Enter Student ID : ");
                    int addId = sc.nextInt();
                    if (s.containsKey(addId)) {
                        System.out.println("Student ID already exists!");
                    } else {

                        sc.nextLine();

                        System.out.print("Enter Student Name : ");
                        String addName = sc.nextLine();

                        s.put(addId, addName);

                        System.out.println("Student Added Successfully.");
                    }

                    break;

               
                case 2:

                    System.out.print("Enter Student ID to Search : ");
                    int searchId = sc.nextInt();

                    if (s.containsKey(searchId)) {
                        System.out.println("Student Found");
                        System.out.println("Student ID : " + searchId);
                        System.out.println("Student Name : " + s.get(searchId));
                    } else {
                        System.out.println("Student Not Found");
                    }

                    break;

        
                case 3:

                    System.out.print("Enter Student ID to Update : ");
                    int updateId = sc.nextInt();

                    if (s.containsKey(updateId)) {

                        sc.nextLine();

                        System.out.print("Enter New Student Name : ");
                        String newName = sc.nextLine();

                        s.put(updateId, newName);

                        System.out.println("Student Details Updated Successfully.");
                    } else {
                        System.out.println("Student Not Found");
                    }

                    break;

                // Remove Student
                case 4:

                    System.out.print("Enter Student ID to Remove : ");
                    int removeId = sc.nextInt();

                    if (s.containsKey(removeId)) {

                        s.remove(removeId);

                        System.out.println("Student Removed Successfully.");
                    } else {
                        System.out.println("Student Not Found");
                    }

                    break;

                // Display All Students
                case 5:

                	if (s.isEmpty()) {
                	    System.out.println("No Student Records Available.");
                	} 
                	else {

                	    System.out.println("\n------ Student Records ------");

                	    for (Integer id : s.keySet()) {

                	        System.out.println("Student ID : " + id);
                	        System.out.println("Student Name : " + s.get(id));
                	        System.out.println("----------------------------");
                	    }
                	}
                    break;

              
                case 6:

                    System.out.print("Enter Student ID : ");
                    int checkId = sc.nextInt();

                    if (s.containsKey(checkId)) {
                        System.out.println("Student Exists.");
                    } else {
                        System.out.println("Student Does Not Exist.");
                    }

                    break;

                // Total Students
                case 7:

                    System.out.println("Total Number of Students : " +s.size());

                    break;

                // Exit
                case 8:

                    System.out.println("Thank You....");
                    System.exit(0);

                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}