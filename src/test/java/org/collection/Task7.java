package org.collection;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

//Day 9 Ques 5
public class Task7 {
public static void main(String[] args) {
	Map<Integer, String> a=new HashMap();
	a.put(10, "java");
	a.put(20, "sql");
	a.put(30, "oops");
	a.put(40, "Sql");
	a.put(50, "oracles");
	a.put(60, "DB");
	a.put(10, "selenium");
	a.put(50, "API");
	a.put(40, "Appium");
	
	Set<Entry<Integer, String>> entrySet = a.entrySet();
	for(Entry<Integer, String> b:entrySet) {
		System.out.println(b.getKey());
		System.out.println(b.getValue());

}
}}
