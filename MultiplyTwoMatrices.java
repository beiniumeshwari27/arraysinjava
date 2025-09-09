package com.codegnan.arrays;

import java.util.Scanner;

public class MultiplyTwoMatrices {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter number of rows in first matrix");
		int rowsA=scanner.nextInt();
		System.out.println("Enter number of columns in first matrix");
		int columnsA=scanner.nextInt();
		System.out.println("enter number of rows in second matrix");
		int rowsB=scanner.nextInt();
		System.out.println("Enter number of columns in second matrix");
		int columnsB=scanner.nextInt();
		int[][]matrixA=new int[rowsA][columnsA];
		int[][]matrixB=new int[rowsB][columnsB];
		int[][]product=new int[rowsA][columnsB];
		System.out.println("enter elements of first matrix");
		for(int i=0;i<rowsA;i++) {
			for(int j=0;j<columnsA;j++) {
				matrixA[i][j]=scanner.nextInt();
			}
		}
		System.out.println("enter elements of second matrix");
		for(int i=0;i<rowsB;i++) {
			for(int j=0;j<columnsB;j++) {
				matrixB[i][j]=scanner.nextInt();
			}
		}
		for(int i=0;i<rowsA;i++) {
		for(int j=0;j<columnsB;j++) {
		int sum=0;
		for(int k=0;k<columnsA;k++) {
			sum+=matrixA[i][k]*matrixB[k][j];
			}
		product[i][j]=sum;
		}
		}
		System.out.println("product matrix");
		for(int[]row:product) {
			for(int value:row) {
				System.out.println(value+" ");
				
			}
			System.out.println();
			
		}
		scanner.close();
		

	}

}
