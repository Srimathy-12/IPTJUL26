package org.collection;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

//Day 8 ques 6
public class Task6 {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	 
	Set<Object> a=new LinkedHashSet();

	System.out.println("EmpID");	
	int empID = s.nextInt();
	a.add(empID);
	
	System.out.println("name");
	String name = s.next();
	a.add(name);
	
	System.out.println("Phone");
	long Phone = s.nextLong();
	a.add(Phone);
	
	System.out.println("Gender");
	String Gender = s.next();
	a.add(Gender);
	
	System.out.println("Salary");
	String salary = s.next();
	a.add(salary);
}
}
