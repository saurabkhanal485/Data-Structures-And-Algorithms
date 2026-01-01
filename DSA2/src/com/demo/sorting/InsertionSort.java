package com.demo.sorting;

public class InsertionSort {
	
	public void MyInsertionSort(char[] arr) {
		int n=arr.length;
		
		for(int i=1; i<n; i++) {
			char key=arr[i];
			int j=i-1;
			int shifts=0;
			
			while(j>=0 && arr[j]>key) {
				arr[j+1]=arr[j];
				j--;
				shifts++;
			}
			
			arr [j+1]=key;
			System.out.println("Iteration"+i+"Shifts"+shifts+"elements");
				
			}
		
		}
	
	public void displayArr(char [] arr) {
		for(char c:arr) {
			System.out.print(c+"");
		}
		System.out.println();
	}
	}



