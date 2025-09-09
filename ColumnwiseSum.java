package com.codegnan.arrays;

import java.util.Scanner;

public class ColumnwiseSum {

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
				System.out.println("enter elements ["+i+"]+["+j+"]:");
				matrix[i][j]=scanner.nextInt();
				}
		}
		System.out.println("columns wise sum:");
		for(int column=0;column<colums;column++) {
			int sum=0;
			for(int[]row:matrix) {
				sum+=row[column];
				
			}
			System.out.println("Sumof column"+(column+1)+"is:"+sum);
			
		}
		scanner.close();

	}

}
