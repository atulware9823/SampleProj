package com.star.pattern;

import java.util.Scanner;

public class One {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Enter no of rows: ");
			int n = scanner.nextInt();
			for (int i = 1; i <= n; i++) {
				for (int j = 1; j <= i; j++) {
					System.out.print("* ");
				}
				System.out.println();
			}
		}

		/*
		 * try (Scanner scanner = new Scanner(System.in)) {
		 * System.out.println("Enter no of rows: "); int n = scanner.nextInt(); for (int
		 * i = 1; i <= n; i++) { for (int j = i; j <= n; j++) { System.out.print("* ");
		 * } System.out.println(); } }
		 */
	}

}
