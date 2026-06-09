package com.collections.cursors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

class Employee{
	int id;
	String name;
	double salary;
	
	
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
}



class EmployeeManagementSystem {
	public static void main(String[] args) {
		ArrayList<Employee> e=new ArrayList<Employee>();
		e.add(new Employee(1,"Surekha", 35000.0));
		e.add(new Employee(1,"rekha", 45000.0));
		e.add(new Employee(1,"Sushma", 25000.0));
		e.add(new Employee(1,"Bhanu", 55000.0));
		e.add(new Employee(5,"rani", 15000));
		
		System.out.println("All the Employees...");
		Iterator<Employee> it=e.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		ListIterator<Employee> e1=e.listIterator();
		while(e1.hasNext()) {
			
			Employee em=e1.next();
			if(em.salary<20000) {
				e1.remove();
			}
			
		}
		
		
		  System.out.println("\nAfter Removing Employees with salary < 20000:");
	        Iterator<Employee> it3 = e.iterator();
	        while (it3.hasNext()) {
	            System.out.println(it3.next());
	        }
		}


}
