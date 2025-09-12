package com.codegnan.arrays;

public class RotateLeft {
	

	    // Method to rotate array of length 3 to the left
	    public static int[] rotateLeft(int[] nums) {
	        return new int[]{nums[1], nums[2], nums[0]};
	    }

	    // Main method to test
	    public static void main(String[] args) {
	        int[] arr1 = {1, 2, 3};
	        int[] arr2 = {5, 11, 9};
	        int[] arr3 = {7, 0, 0};

	        // Printing results
	        int[] result1 = rotateLeft(arr1);
	        int[] result2 = rotateLeft(arr2);
	        int[] result3 = rotateLeft(arr3);

	        System.out.println(result1[0] + " " + result1[1] + " " + result1[2]);
	        System.out.println(result2[0] + " " + result2[1] + " " + result2[2]);
	        System.out.println(result3[0] + " " + result3[1] + " " + result3[2]);
	    }
	}

		    