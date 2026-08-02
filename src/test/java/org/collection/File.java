package org.collection;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class File {
	public static void main(String[] args) {
		List<Integer> Li=new LinkedList();
		Li.add(10);
		Li.add(20);
		Li.add(30);
		 System.out.println(Li);
		 
		 List<String> Li1= new LinkedList();
		 Li1.add("Sri");
		 Li1.add("Praisy");
		 System.out.println(Li1);
		 
		 List Li2=new ArrayList();
		 Li2.add(30);
		 Li2.add(40);
		 System.out.println(Li2);
		 
//		 Li.addAll(Li2);
//		 System.out.println(Li);
		 
//		 Li.retainAll(Li2);//common value ll print
//		 System.out.println(Li);
//		 
//		 Li.removeAll(Li2);//remove Li2 and common value in Li1
//		 System.out.println(Li);
		 
		 System.out.println("===for loop");
		 for(int i=0; i<Li.size(); i++) {
			 Integer a = Li.get(i);
			 System.out.println(a);
		 }
		 System.out.println("===for each loop");
		 //for(wrapper cls --datatype class )
		 for(String b:Li1) {
		 System.out.println(b);
			
		 System.out.println("Developer code");
		
		 
		 
		 }} 
		}
// System.out.println("work done by Developer");
//System.out.println("Developer code working properly");
