package org.collection;
import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;
//Map
public class Maptype {
	public static void main(String[] args) {
		//HashMap
		Map<String, Integer> a=new HashMap();
		a.put("Sri", 26);
		a.put("Praisy", 26);
		a.put("Nat", 3);
		a.put("Joel", 1);
		a.put("Ruth", 55);
		a.put(null, 20);
		a.put("Ruth", 20);
		System.out.println("---hashmap---");
		//ll print duplicate key--random order 
		//01 key null, n key null
		System.out.println(a);
		
		//LinkedHashMap
		Map<String, Integer> a1=new LinkedHashMap();
		a1.put("Sri", 26);
		a1.put("Praisy", 26);
		a1.put("Nat", 3);
		a1.put("Joel", 1);
		a1.put("Ruth", 55);
		a1.put(null, 20);
		System.out.println("---linked hashmap---");
		//ll print duplicate key--insertion order 
		//01 key null, n key null
		System.out.println(a1);
		
		//TreeMap--ascii order, wont allow null
		Map<String, Integer> a2=new TreeMap();
		a2.put("Sri", 26);
		a2.put("Praisy", 26);
		a2.put("Nat", 3);
		a2.put("Joel", 1);
		a2.put("Ruth", 55);
		System.out.println("---TreeMap---");
		System.out.println(a2);
		
		//Hashtable--random order, wont allow null
		Map<String, Integer> a3=new Hashtable();
		a3.put("Sri", 26);
		a3.put("Praisy", 26);
		a3.put("Nat", 3);
		a3.put("Joel", 1);
		a3.put("Ruth", 55);
		System.out.println("---Hashtable---");
		System.out.println(a3);
		
		int size = a3.size();
		System.out.println(size);
		
		Collection<Integer> values = a3.values();
		System.out.println(values);
		
		Set<String> keySet = a3.keySet();
		System.out.println(keySet);
		
		boolean containsKey = a3.containsKey("joel");
		//small letter gave so false coz case sensitive
		System.out.println(containsKey);
		
		boolean containsValue = a3.containsValue(1);
		System.out.println(containsValue);
		
		a3.remove("Ruth");
		System.out.println(a3);
		
		System.out.println("---for each loop---");
		Set<Entry<String, Integer>> entrySet = a3.entrySet();
		//set wont allow duplicates
//combination of key and value, value based so use for each loop
		for(Entry<String, Integer> b:entrySet) {
			System.out.println(b);
			
			String key = b.getKey();
			System.out.println(key);
			
			Integer value = b.getValue();
			System.out.println(value);
			
			
		}
	}

}
