package com.star.pattern;

import java.util.Scanner;

public class Three {
	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Enter no of rows: ");
			int rows = scanner.nextInt();
			for (int i = 1; i <= rows; i++) {
				for (int j = rows - i; j > 0; j--) {
					System.out.print("* ");
				}
				System.out.println();
			}
		}
	}

}
