package com.geek.practice;

import java.util.Scanner;

public class BinToDec {

	public static void bToD(int binNo) {

		int decNo = 0;

		int pwTwo = 1;

		while (binNo > 0) {
			int unitDigit = binNo % 10;
			if (unitDigit == 0 || unitDigit == 1) {
				decNo += unitDigit * pwTwo;
				binNo /= 10;
				pwTwo *= 2;
			} else {
				System.out.println("Entered number is not binary, Try again");
				System.exit(0);
			}
		}
		System.out.println("Decimal: " + decNo);

	}

	public static void main(String[] args) {

		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Binary: ");
			int binNo = scanner.nextInt();

			bToD(binNo);
		}

	}

}
