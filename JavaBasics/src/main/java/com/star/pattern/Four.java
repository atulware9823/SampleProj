package com.star.pattern;

import java.util.Scanner;

public class Four {
	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Enter no of rows: ");
			int rows = scanner.nextInt();
			for (int i = 1; i <= rows/2+1; i++) {
				for (int j = 1; j <= i; j++) {
					System.out.print("* ");
				}
				System.out.println();
			}
			for(int i=1;i<=rows/2;i++) {
				for(int j=rows/2+1-i;j>0;--j) {
					System.out.print("* ");
				}
				System.out.println();
			}
		}
	}

}
