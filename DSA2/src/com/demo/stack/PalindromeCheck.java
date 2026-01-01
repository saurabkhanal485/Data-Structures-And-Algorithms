package com.demo.stack;

import com.demo.stack.MyStack;
import com.demo.array.RepalceWirhOtherSum;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class PalindromeCheck {
	
	private static int[] additionOfDigits(int[] arr) {
		int[] arr2 = new int[arr.length];
		for (int i=0; i<arr.length; i++) {
			int sum=0;
			for (int j=0; j<arr.length; j++) {
				if(i!=j) {
					sum+=arr[j];
				}
				
			}
			arr2[i]=sum;
		}
		return arr2;
	}
	
	public static void main(String [] args) {
		/*Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a String to check palindrome or not");
		String input = sc.nextLine();
		
		MyStack stack =new MyStack(input.length());
		
		
		for(int i=0; i<input.length(); i++) {
			stack.push(input.charAt(i));
		}
		
		StringBuilder reversed=new StringBuilder();
		while(!stack.isEmpty()) {
			
			reversed.append(stack.pop());
			
		}
		
		if(input.equalsIgnoreCase(reversed.toString())) {
			System.out.println("String is Palindrome");
		}else {
			System.out.println("String is not palindrome");
			
		}
		*/
		
		System.out.println("=======================");
		
		int[] arr =new int[] { 1, 2, 3, 4, 6};
		
		
		additionOfDigits(arr);
	
		IntStream.of(additionOfDigits(arr)).forEach(e -> System.out.print(e + " , "));
		
		
	}
}



