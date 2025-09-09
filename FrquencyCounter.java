package com.codegnan.arrays;

public class FrquencyCounter {
// initialize the array with some sample elements
	public static void main(String[] args) {
		int[] array= {1,2,3,2,1,4,3,5,1};
		// boolean array to track which element have been processed already
		boolean[]processed=new boolean[array.length];
		for(int i=0;i<array.length;i++) {
			//if the element at index i has already been processed skip it 
			if(processed[i]) {
				continue;
				
			}
			//initialize the count for the current element
			int count=1;
			//inner for loop to compare the current element the rest of elements
			for(int j=i+1;j<array.length;j++) {
				//if the element at index j is equal to the element at index i
				if(array[j]==array[i]) {
					count++;//increment the count for that element
					processed[j]=true;//mark the element at index j as 
					
				}
			}
			System.out.println(array[i]+"ocurs"+count+"Times");
		}
	}
}
