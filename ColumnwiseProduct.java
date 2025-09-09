package com.codegnan.arrays;

import java.util.Scanner;

public class ColumnwiseProduct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter number of rows");
		int rows=scanner.nextInt();
		System.out.println("Enter number of colums");
		int colums=scanner.nextInt();
		int[][]matrix=new int[rows][colums];
		int[]columnproduct=new int[colums];
		System.out.println("Enter elements of the matrix:");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<colums;j++) {
				matrix[i][j]=scanner.nextInt();
				}
		}
		for(int j=0;j<colums;j++){
			int product=1;
			for(int i=0;i<rows;i++) {
				product*=matrix[i][j];
			
			}
			columnproduct[j]=product;
		}
		System.out.println("Column wise product:");
		for(int product:columnproduct) {
			System.out.println(product+" ");
			
		}
		System.out.println();
		scanner.close();
	}




	}


