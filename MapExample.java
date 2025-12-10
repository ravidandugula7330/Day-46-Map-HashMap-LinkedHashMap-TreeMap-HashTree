package com.codegnan.Map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapExample {
	public static void main(String[] args) {
		
		// put(key, value)--> add entries to the map
		Map<String, Integer> studentMarks=new HashMap<>();
		studentMarks.put("Arjun", 98);
		studentMarks.put("Harshi", 90);
		studentMarks.put("Ravi", 96);
		studentMarks.put("Sathish", 95);
		studentMarks.put("Vinay", 91);
		
		// putAll(Map m)
		Map<String, Integer> newStudents=new HashMap<>();
		newStudents.put("virat", 100);
		newStudents.put("Rohit", 99);
		newStudents.put("Dhoni", 99);
		studentMarks.putAll(newStudents);
		
		//get(key)--> returns the value associated with the key.
		System.out.println("Marks of Arjun "+studentMarks.get("Arjun"));
		
		// remove(key)
		System.out.println("Removed Sathish marks: "+studentMarks.remove("Sathish"));
		
		// contains key
		System.out.println("is Ravi Present? "+studentMarks.containsKey("Ravi"));
		
		// contains value
		System.out.println("Any student scored 100 ? "+studentMarks.containsValue(100));
		
		//Empty
		System.out.println("is map empty: "+studentMarks.isEmpty());
		
		//size()
		System.out.println("Total Students: "+studentMarks.size());
		
		//keySet studentName
		Set<String>studentNames=studentMarks.keySet();
		System.out.println("Student Names: "+ studentNames);
		
		//values()--> return all values of a collection
		Collection<Integer> marks=studentMarks.values();
		System.out.println("Marks: "+marks);
		
		//entrySet
		Set<Map.Entry<String, Integer>> entries=studentMarks.entrySet();
		System.out.println("All Entries");
		for(Map.Entry<String, Integer> entry:entries) {
			System.out.println(entry.getKey()+"--->"+entry.getValue());
		}
		
		// clear 
		studentMarks.clear();
		System.out.println("Map cleared. is Empty? "+studentMarks.isEmpty());
	}

}