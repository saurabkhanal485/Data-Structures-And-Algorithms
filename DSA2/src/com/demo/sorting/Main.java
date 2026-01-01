package com.demo.sorting;

import java.util.Scanner;

import com.demo.sorting.InsertionSort;

public class Main {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number of characters");
		
		int n=sc.nextInt();
		sc.nextLine();
		
		
		char[]arr=new char[n];
		
		System.out.println("Enter Characters:");
		
		for(int i=0; i<n; i++) {
			String input=sc.nextLine();
			
			if(input.length()>0) {
				arr[i]=input.charAt(0);
			}
		}
		
		InsertionSort sorter= new InsertionSort();
		
		System.out.println("original array");
		sorter.displayArr(arr);
		
		sorter.MyInsertionSort(arr);
		System.out.println("Sorted Array:");
		sorter.displayArr(arr);
	}

}
