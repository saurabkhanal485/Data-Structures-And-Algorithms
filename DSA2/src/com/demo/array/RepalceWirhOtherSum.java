package com.demo.array;

public class RepalceWirhOtherSum {
	private int [] arr ;
	private int size;
	public RepalceWirhOtherSum(int len) {
		super();
	
		size = len;
		
		arr = new int[size];
	}
	
	
	private void additionOfDigits(int[] arr) {
		int[] arr2 = new int[arr.length];
		for (int i=0; i<arr.length; i++) {
			int sum=0;
			for (int j=0; j<arr.length; j++) {
				if(arr[i]!=arr[j]) {
					sum+=arr[i];
				}
				
			}
			arr2[i]=sum;
		}
	}
	
	
}
