package com.star.pattern;

import java.util.Scanner;

public class Two {
	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Enter no of rows: ");
			int rows = scanner.nextInt();
			for (int i = 1; i <= rows; i++) {
				for (int j = 1; j <= rows; j++) {
					if (j <= rows - i) {
						System.out.print("  ");
					} else {
						System.out.print(" *");
					}
				}
				System.out.println();
			}
		}
	}

}
