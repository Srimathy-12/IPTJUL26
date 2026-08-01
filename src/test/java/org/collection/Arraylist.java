package org.collection;

import java.util.ArrayList;
import java.util.List;

public class Arraylist {
	public static void main(String[] args) {
		//ArrayList
		//Datatype objectname=new classname();
		List li= new ArrayList();
		li.add(50);
		li.add("Praisy");
		li.add('G');
		li.add(123456789l);
		li.add(32000);
		li.add(34.567f);
		li.add(true);
		li.add(null);
		li.add(50);
		//for horizontal output
		System.out.println(li);
		
		System.out.println("---for loop---");
		for(int i=0; i<li.size(); i++) {
//returntype object coz it is combination of all datatypes
		Object a = li.get(i);
			System.out.println(a);
		}
		System.out.println("---for each loop---");
		//all datatype so object not int
		for(Object b:li) {
			System.out.println(b);			
		}
		System.out.println("---size--");
		int size = li.size();
		System.out.println(size);
		
		System.out.println("---index of--");
		int indexOf = li.indexOf(32000);
		System.out.println(indexOf);
		
		System.out.println("---last index of--");
		int lastIndexOf = li.lastIndexOf(50);
		System.out.println(lastIndexOf);
		
		System.out.println("---contains--");
		boolean contains = li.contains("Sri");
		System.out.println(contains);
		
		System.out.println("---remove--");
		Object remove = li.remove(5);
		System.out.println(remove);
		
		System.out.println("---get---");
		Object object = li.get(4);
		System.out.println(object);		
	}
}
