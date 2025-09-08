package com.example.lambdaexpressions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// () -> {};
		/*
		 * 1. When using a functional interface with a lambda expression – You define a
		 * functional interface and provide its implementation using a lambda
		 * expression. 
		 * 2. WhiWhile implementing Runnable – You can use a lambda
		 * expression to provide the implementation of the run() method instead of
		 * creating an anonymous class.
		 */

		User user = () -> {
			System.out.println("Successfully implemented lambda - 01");
		};
		user.ShowUserName();
		
		AddData addData = (name) -> {
			System.out.println("Successfully implemented lambda - 01 " + name);
		};
		addData.ShowUpdatedData("Cogratutlations !! ");
		
		Runnable r1 = () -> {
			System.out.println("Successfully implemented lambda with runnable");
		};
		r1.run();
		
		// Part - 2 
		
		// 1. Use of Function interface.
		Function<String,Integer> countLength = name -> name.length();
		System.out.println("Length of word is - " + countLength.apply("Ram"));
		
		// 2. Use of Predicate interface.
        Predicate<Integer> isEven = value -> value % 2 == 0;
		System.out.println("The given number is even ? - " + isEven.test(16));
		
		// Part - 3 with collections.
		ArrayList<String> ar1 = new ArrayList <>(Arrays.asList("Ram","Sham","Anand","Priya"));
		ar1.forEach(names -> {System.out.println(names);});
		ar1.sort((a,b)-> a.compareTo(b));
		ar1.forEach(names -> {System.out.println(names);});
		
		// Method reference
		ArrayList<Integer> ar2 = new ArrayList <>(Arrays.asList(50,45,20,10,00,02,0));
		ar2.forEach(System.out::println);
		ar2.sort(Integer::compareTo);
		ar2.forEach(System.out::println);
		
		

	}
}
