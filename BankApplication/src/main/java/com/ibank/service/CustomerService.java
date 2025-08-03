package com.ibank.service;

import java.util.Scanner;

public class CustomerService {
	public int accountBalance = 10000;
	int otp, genOtp;
	Scanner scanner = new Scanner(System.in);

	public void deposit() {
		System.out.println("Your current balance: " + accountBalance);
		System.out.println("Enter ammount to deposit: ");
		int bal = scanner.nextInt();
		accountBalance += bal;
		System.out.println("Your balance after deposit: " + accountBalance);
	}

	public void withdraw() {
		System.out.println("Your current balance: " + accountBalance);
		System.out.println("Enter ammount to withdraw: ");
		int bal = scanner.nextInt();
		if (bal > accountBalance) {
			System.out.println("Insufficient Fund");
		} else {
			accountBalance -= bal;
			System.out.println("Your balance after Withdrawl: " + accountBalance);
		}
	}

	public void transfer() {
		System.out.println("Your current balance: " + accountBalance);
		System.out.println("Enter ammount to Transfer: ");
		int bal = scanner.nextInt();
		if (bal > accountBalance) {
			System.out.println("Insufficient Fund");
		} else {
			genOtp = generateOtp();
			System.out.println(genOtp + "\nPlease enter OTP to proceed: ");
			otp = scanner.nextInt();
			if (otp == genOtp) {
				accountBalance -= bal;
				System.out.println("Your balance after Transfer: " + accountBalance);
			}
		}
	}

	public void logout() {
		System.out.println("Successfully Logged out");
		System.exit(0);
	}

	int generateOtp() {
		return (int) (Math.random() * 9000 + 1000);
	}
}