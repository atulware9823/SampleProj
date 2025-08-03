package com.learn;

import java.util.Scanner;

public class BinNoAddition {

	public static void binAdd(long num1, long num2) {
		int[] res = new int[20];
		int i = 0;
		int remainder = 0;
		while (num1 % 10 != 0 || num2 % 10 != 0) {
			res[i] = (int) ((num1 % 10 + num2 % 10 + remainder) % 2);
			remainder = (int) ((num1 % 10 + num2 % 10 + remainder) / 2);
			num1 /= 10;
			num2 /= 10;
			i++;
		}
		if (remainder != 0) {
			res[i++] = remainder;
		}
		--i;

		for (; i >= 0; i--) {
			System.out.print(res[i]);
		}
	}

	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter two binary no: ");
			long num1 = sc.nextLong();
			long num2 = sc.nextLong();

			binAdd(num1, num2);
		}
	}

}
