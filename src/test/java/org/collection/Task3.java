package org.collection;
import java.util.ArrayList;
//Day 7 Ques 11.1
import java.util.LinkedList;
import java.util.List;

public class Task3 {
	public static void main(String[] args) {

	List<Integer> Li=new ArrayList();
	Li.add(10);
	Li.add(20);
	Li.add(30);
	Li.add(90);
	Li.add(10);
	Li.add(10);
	Li.add(40);
	Li.add(50);
	
	List<Integer> Li1=new ArrayList();
	Li1.add(30);
	Li1.add(40);
	Li1.add(50);
	Li1.add(60);
	Li1.add(80);
	
	Li.removeAll(Li1);
	System.out.println(Li);
}
}