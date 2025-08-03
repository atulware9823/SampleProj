package com.learn;

import java.util.Scanner;

public class MultTable {

	public static void multTable(int n) {
		int s = 1;
		int r = 0;
		while (s <= 10) {
			r = n * s;
			System.out.println(n + " X " + s + " = " + r);
			s++;
		}
	}

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Please enter any number: ");
			int n = scanner.nextInt();
			multTable(n);
		}
	}

}