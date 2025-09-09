package com.codegnan.arrays;
import java.util.Scanner;
public class SumOfArray {

	public static void main(String[] args) {
		        Scanner scanner = new Scanner(System.in);

		        System.out.print("Enter the size of the array: ");
		        int size = scanner.nextInt();

		        int[] numbers = new int[size];
		        int sum = 0;

		        System.out.println("Enter the elements of the array:");
		        for (int i = 0; i < size; i++) {
		            numbers[i] = scanner.nextInt();
		        }

		        for (int i = 0; i < numbers.length; i++) {
		            sum += numbers[i];
		        }

		        System.out.println("Sum of array elements is: " + sum);
		        
		        scanner.close();
		    }
		

	}


