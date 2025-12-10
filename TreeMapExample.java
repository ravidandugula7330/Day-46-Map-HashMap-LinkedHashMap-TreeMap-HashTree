package com.codegnan.Map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {

	public static void main(String[] args) {
		/*TreeMap<String ,String>map=new TreeMap<>();
		map.put("AAA","111");
		map.put("EEE","222");
		map.put("CCC","333");
		map.put("DDD","444");
		map.put("CCC","555");
		System.out.println(map);*/
		
		
		//hash map
		HashMap<Person,Integer>h=new HashMap<>();
		h.put(new Person(1,"Malli","arjun@gmail.com"),666);
		h.put(new Person(7,"","malli@gmail.com"),111);
		h.put(new Person(5,"neha","sneha@gmail.com"),000);
		h.put(new Person(3,"mounika","shaamalli@gmail.com"),999);
		h.put(new Person(8,"anusha","anu123@gmail.com"),777);
		h.put(new Person(6,"ravi","ravi789@gmail.com"),222);
		h.put(new Person(9,"divya","Divya007@gmail.com"),333);
		h.put(new Person(2,"vikram","vikram@gmail.com"),555);
		h.put(new Person(10,"rajesh","rajesh321@gmail.com"),666);
		h.put(new Person(4,"priya","priya555@gmail.com"),666);
		System.out.println(h);
		System.out.println("printing entries one by one");
		for(Map.Entry<Person, Integer> entry : h.entrySet()) {
			System.out.println(entry.getKey() + "=======>"+entry.getValue());
		}
		
		
		System.out.println("LinkedHashMap");
		LinkedHashMap<Person,Integer>h1=new LinkedHashMap<>();
		h1.put(new Person(1,"Malli","arjun@gmail.com"),666);
		h1.put(new Person(7,"","malli@gmail.com"),111);
		h1.put(new Person(5,"neha","sneha@gmail.com"),000);
		h1.put(new Person(3,"mounika","shaamalli@gmail.com"),999);
		h1.put(new Person(8,"anusha","anu123@gmail.com"),777);
		h1.put(new Person(6,"ravi","ravi789@gmail.com"),222);
		h1.put(new Person(9,"divya","Divya007@gmail.com"),333);
		h1.put(new Person(2,"vikram","vikram@gmail.com"),555);
		h1.put(new Person(10,"rajesh","rajesh321@gmail.com"),666);
		h1.put(new Person(4,"priya","priya555@gmail.com"),666);
		System.out.println(h1);
		System.out.println("printing entries one by one");
		for(Map.Entry<Person, Integer> entry : h1.entrySet()) {
			System.out.println(entry.getKey() + "=======>"+entry.getValue());
		}
		System.out.println("TreeMap");
		TreeMap<Person,Integer>h2=new TreeMap<>(new CustomComparator());
		h2.put(new Person(1,"Malli","arjun@gmail.com"),666);
		h2.put(new Person(7," arjun","malli@gmail.com"),111);
		h2.put(new Person(5,"neha","sneha@gmail.com"),000);
		h2.put(new Person(3,"mounika","shaamalli@gmail.com"),999);
		System.out.println(h2);
		System.out.println("printing entries one by one");
		for(Map.Entry<Person, Integer> entry : h2.entrySet()) {
			System.out.println(entry.getKey() + "=======>"+entry.getValue());
		}
	}

}
