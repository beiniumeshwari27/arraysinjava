package com.codegnan.arrays;


import java.util.Scanner;

public class RowwiseProduct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter number of rows");
		int rows=scanner.nextInt();
		System.out.println("Enter number of colums");
		int colums=scanner.nextInt();
		int[][]matrix=new int[rows][colums];
		int[]rowproduct=new int[rows];
		System.out.println("Enter elements of the matrix:");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<colums;j++) {
				matrix[i][j]=scanner.nextInt();
				}
		}
		for(int i=0;i<rows;i++){
			int product=1;
			for(int j=0;j<colums;j++) {
				product*=matrix[i][j];
			
			}
			rowproduct[i]=product;
		}
		System.out.println("Row wise product:");
		for(int product:rowproduct) {
			System.out.println(product+" ");
			
		}
		System.out.println();
		scanner.close();
	}

}
