package com.demo.Array;
import java.util.Scanner;
public class SumofArray {

    public static int SumOfDigits(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }


    public static boolean isPrime(int number) {
           if (number <= 1) {
            return false;
        }

    
        if (number == 2) {
            return true;
        }

   
        if (number % 2 == 0) {
            return false;
        }

      
        for (int i = 3; i * i <= number; i += 2) {
            if (number % i == 0) {
                return false; 
            }
        }

        return true;
    }

   
    public static long factorial(int n) {
        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
            return -1;
        }
        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        return factorial;
    }
    public static int[] cpyArray(int[] arr) {
    	int[] arr1 = new int[arr.length];
    	for (int i=0;i<arr.length; i++) {
    		arr1[i]=arr[i];
    	}
    	return arr1;
    }

    public static void main(String[] args) {
        int[] arr = {4, 13,23, 45, 78, 90, 99,};

      
        for (int num : arr) {
            int sumDigits = SumOfDigits(num);
         
            System.out.println("Sum of digits for " + num + " is " + sumDigits);
        }

        System.out.println("----------------------------------------");

       int maxPrime=0;
        for (int num : arr) {
        
            if (isPrime(num)) {
            	if(maxPrime < num) {
            		maxPrime=num;
            	}
                System.out.println("Factorial of prime number " + num + " is " + factorial(num));
            } else {
                System.out.println(num + " is not a prime number, skipping factorial calculation.");
            }
        }
        System.out.println("Maximum Prime number is : " + maxPrime);
        
        int[] copiedArray = cpyArray(arr);
        System.out.println("The copy of original array is : ");
        
        for(int n : copiedArray) {
        	System.out.println(n);
        }
        
        
        
        String[] strarr = new String[20];
        Scanner sc =new Scanner(System.in);
        for(String str : strarr) {
        	str=sc.next();
        }
        
        for(String str : strarr) {
        	System.out.println(str);
        }
        
        
    }
}
