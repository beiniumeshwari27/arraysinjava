package com.codegnan.arrays;

import java.util.Scanner;

public class AddOfMatrices {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter number of rows");
		int rows=scanner.nextInt();
		System.out.println("Enter number of columns");
		int columns=scanner.nextInt();
		int[][]matrixA=new int[rows][columns];
		int[][]matrixB=new int[rows][columns];
		int[][]SumMatrix=new int[rows][columns];
		System.out.println("Enter elementsof first matrix:");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<columns;j++) {
				matrixA[i][j]=scanner.nextInt();
				}
		}
		System.out.println("Enter the elements of second matrix:");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<columns;j++) {
				matrixB[i][j]=scanner.nextInt();
			}
		}
		for(int i=0;i<rows;i++) {
			for(int j=0;j<columns;j++) {
				SumMatrix[i][j]=matrixA[i][j]+matrixB[i][j];
			}
		}
		System.out.println("Sum Matirx:");
		for(int[]row:SumMatrix) {
			for(int value:row) {
				System.out.println(value+" ");
				
			}
			System.out.println();
			
		}
		scanner.close();
		}

}
