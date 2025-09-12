package com.codegnan.arrays;

public class FirstLast6 {
// Method to check if 6 is first or last
		    public static boolean firstLast6(int[] arr) {
		        return (arr[0] == 6 || arr[arr.length - 1] == 6);
		    }
             public static void main(String[] args) {
		        int[] arr1 = {6, 1, 2};
		        int[] arr2 = {1, 2, 6};
		        int[] arr3 = {1, 2, 3};

		        System.out.println(firstLast6(arr1)); 
		        System.out.println(firstLast6(arr2)); 
		        System.out.println(firstLast6(arr3)); 	    }
		
	}


