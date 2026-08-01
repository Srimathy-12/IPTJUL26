package org.collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

//sets--interface, value based
public class Setstypes {
	public static void main(String[] args) {
		//Interface (classname) object=new classname();
		//Hashset--random order
		Set a=new HashSet();
		a.add(25);
		a.add("Sri");
		a.add('G');
		a.add(7825957063l);
		a.add(96.56f);
		a.add(true);
		a.add(25);
		a.add(null);
		//wont allow duplicate, but support null
		System.out.println(a);
		
		//LinkedHashset--insertion order
		Set a1=new LinkedHashSet();
		a1.add(25);
		a1.add("Sri");
		a1.add('G');
		a1.add(7825957063l);
		a1.add(96.56f);
		a1.add(true);
		a1.add(25);
		a1.add(null);
		//wont allow duplicate, but support null
		System.out.println(a1);
		
		//TreeSet--use generic or ll show err
		//Ascii ascending order ll print
		Set<String> a2=new TreeSet();
		a2.add("Sri");
		a2.add("praisy");
		a2.add("Natasha");
		a2.add("Joel");
		a2.add("Ruth");
		a2.add("25");
		
		System.out.println(a2);
		
		int s = a.size();
		System.out.println(s);//wont add duplicate
		
		boolean contains = a.contains('g');
		System.out.println(contains);//small g case sensitive
		
		a.addAll(a2);
		System.out.println(a);//string a2 so print duplicate 
		
		a.remove(true);//true only ll remove
		System.out.println(a);
		
		a.removeAll(a2);
		System.out.println(a);//common val & a2 ll remove
		
		//use for each loop--value base coz set also val base
		for(Object b:a) {
			System.out.println(b);
		}
		
	}
	}
	
