package org.collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

//DAY 8 QUES 2
public class Task5 {
public static void main(String[] args) {
	Set a=new LinkedHashSet();
	a.add(100);
	a.add(200);
	a.add(300);
	a.add(400);
	a.add(500);
	a.add(700);
	a.add(100);
	a.add(300);
	a.add(500);
	
	Set a1=new LinkedHashSet();
	a1.add(10);
	a1.add(20);
	a1.add(30);
	a1.add(90);
	a1.add(10);
	a1.add(10);
	a1.add(40);
	a1.add(50);
	a1.add(100);
	
//	a.addAll(a1);
//	System.out.println(a);
	
//	a.retainAll(a1);
//	System.out.println(a);

	a.removeAll(a1);
	System.out.println(a);
	
}
}
