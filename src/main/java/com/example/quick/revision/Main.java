package com.example.quick.revision;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] arr = new int [] {10,20,30};
		
		List<Integer> l1 = Arrays.asList(10,20,30,40);
		
		ArrayList<Integer> l2 = new ArrayList<>(Arrays.asList(10,20,30));
		
		ArrayList<ArrayList<Integer>> l3 = new ArrayList<>(Arrays.asList(
				new ArrayList<> (Arrays.asList(10,20,30))
				));

	}

}
