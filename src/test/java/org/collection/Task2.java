package org.collection;
import java.util.ArrayList;
import java.util.List;
//Day 7 Ques 6
public class Task2 {
	public static void main(String[] args) {
		List li=new ArrayList();
		li.add(100);
		li.add(200);
		li.add(300);
		li.add(400);
		li.add(500);
		li.add(600);
		li.add(700);
		li.add(800);
		li.add(900);
		
	Object object = li.get(4);
	System.out.println(object);
	
	Object object2 = li.get(8);
	System.out.println(object2);
	
	System.out.println("---for loop--");
	for(int i=0; i<li.size(); i++) {
		Object a = li.get(i);
		System.out.println(a);
	}
	
	System.out.println("---for each loop---");
	for(Object b:li) {
		System.out.println(b);
	}
		
	}

}
