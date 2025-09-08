package com.example.map;

import java.util.NavigableMap;
import java.util.TreeMap;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TreeMap<Integer, String> marks = new TreeMap<>();
		marks.put(10, "Science");
		marks.put(20, "Math");
		marks.put(30, "Hindi");
		marks.put(40, "English");
		marks.put(50, "Math");
		System.out.println(marks);
		System.out.println(marks.headMap(20));
		System.out.println(marks.tailMap(30));
		System.out.println(marks.descendingMap());
		System.out.println(marks.subMap(20, 40));
		System.out.println("======================================================");

		NavigableMap<Integer, String> marks1 = new TreeMap<>();
		marks1.put(10, "Science");
		marks1.put(20, "Math");
		marks1.put(30, "Hindi");
		marks1.put(40, "English");
		marks1.put(50, "Math");
		System.out.println(marks1);
		System.out.println(marks1.higherKey(20));
		System.out.println(marks1.lowerKey(50));
		System.out.println(marks1.ceilingKey(25));
		System.out.println(marks1.floorKey(35));

	}
}
