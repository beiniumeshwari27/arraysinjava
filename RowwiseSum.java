package com.codegnan.arrays;

import java.util.Scanner;

public class RowwiseSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter number of rows");
		int rows=scanner.nextInt();
		System.out.println("Enter number of colums");
		int colums=scanner.nextInt();
		int[][]matrix=new int[rows][colums];
		System.out.println("Enter elements of the array from end user");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<colums;j++) {
				System.out.println("enter elements for row"+(i+1)+":");
				matrix[i][j]=scanner.nextInt();
				}
		}
		int rowNumber=1;
		for(int[]row:matrix) {
			int sum=0;
			for(int value:row) {
				sum+=value;
				
			}
			System.out.println("Sumof row"+rowNumber+"is:"+sum);
			rowNumber++;
		}
		scanner.close();
		
		}

	}


