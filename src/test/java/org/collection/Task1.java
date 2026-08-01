package org.collection;
import java.util.ArrayList;
import java.util.List;
public class Task1 {
	public static void main(String[] args) {
		List li=new ArrayList();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(90);
		li.add(10);
		li.add(10);
		li.add(40);
		li.add(50);
		//Day 7 Ques 5, 7
		int indexOf = li.indexOf(10);
		System.out.println(indexOf);
		
		int lastIndexOf = li.lastIndexOf(10);
		System.out.println(lastIndexOf);
		
		int indexOf2 = li.indexOf(50);
		System.out.println(indexOf2);
		
		int indexOf3 = li.indexOf(90);
		System.out.println(indexOf3);
		
		Object object = li.get(2);
		System.out.println(object);
		
		Object remove = li.remove(2);
		System.out.println(remove);
		}
		
	}

