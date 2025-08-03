package com.learn;

import java.util.Scanner;

public class Swap {

	static void withTV(int a, int b) {
		int temp;
		temp = a;
		a = b;
		b = temp;
		System.out.println("After swapping\na:" + a + " b: " + b);
	}

	static void withoutTV(int a, int b) {
		a = a + b;
		b = a - b;
		a = a - b;
		System.out.println("After swapping\na:" + a + " b: " + b);
	}

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Enter two no: ");
			int a = scanner.nextInt();
			int b = scanner.nextInt();
			withTV(a, b);
			withoutTV(a, b);
		}
	}

}
