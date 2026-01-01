package com.demo.stack;
import java.util.Scanner;

public class MyStack {
	
	private char[] stackArray;
	private int top;
	private int maxSize;
	
	
	public MyStack(int size) {
		maxSize=size;
		stackArray=new char[maxSize];
		top=-1;
	}
	
	public void push(char c) {
		if(isFull()) {
			System.out.println("Stack is full.cannot push"+c);
			return;
		}
		stackArray[++top]=c;
	}
	
	

	public char pop() {
		if(isEmpty()) {
			System.out.println("Stack is empty.cannot. cannnot pop");
			return '\0';
		}
		return stackArray[top--];
	}
	
	public void displayStack() {
		if(isEmpty()) {
			System.out.println("Stack is empty");
			return;
		}
		System.out.println("Stack elements (top to bottom)");
		for(int i=top; i>=0;i--) {
			System.out.print(stackArray[i]+" ");
		}
		System.out.println();
	}
	
	
	private boolean isFull() {
		// TODO Auto-generated method stub
		return top == maxSize - 1;
	}

	boolean isEmpty() {
		// TODO Auto-generated method stub
		return top == -1;
	}

}

