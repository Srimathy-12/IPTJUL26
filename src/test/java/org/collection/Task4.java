package org.collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

//Day 8 ques 1.1 &1.2 &3
public class Task4 {
public static void main(String[] args) {
	Set a=new HashSet();
	a.add(10);
	a.add(20);
	a.add(30);
	a.add(40);
	a.add(50);
	a.add(60);
	a.add(70);
	a.add(80);
	a.add(90);
	a.add(10);
	a.add(20);
	
	Set a1=new LinkedHashSet();
	a1.add(10);
	a1.add(20);
	a1.add(30);
	a1.add(40);
	a1.add(50);
	a1.add(60);
	a1.add(70);
	a1.add(80);
	a1.add(90);
	a1.add(10);
	a1.add(20);
	
	Set<Integer>a2= new TreeSet();
	a2.add(10);
	a2.add(20);
	a2.add(30);
	a2.add(40);
	a2.add(50);
	a2.add(60);
	a2.add(70);
	a2.add(80);
	a2.add(90);
	a2.add(10);
	a2.add(20);
	
	System.out.println("Hashset");
	for(Object b:a) {
		System.out.println(b);
	}
	System.out.println("LinkedHashset");
	for(Object c:a1) {
		System.out.println(c);
	}
	System.out.println("Treeset");
	for(Object d:a2) {
		System.out.println(d);
	}
	a.removeAll(a2);
	System.out.println(a);
	 
}
}

