package com.geek.practice;

import java.util.Scanner;

public class DecToBin {

	public static void convert(int n) {

		int[] binNum = new int[1000];
		int i = 0;
		while (n > 0) {
			binNum[i] = n % 2;
			n /= 2;
			i++;
		}

		for (int j = i - 1; j >= 0; j--) {
			System.out.print(binNum[j]);
		}
	}

	public static void main(String[] args) {

		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Decimal No: ");
			int n = scanner.nextInt();
			convert(n);
		}

	}

}
