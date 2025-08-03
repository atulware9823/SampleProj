package com.ibank.controller;

import java.util.Scanner;

import com.ibank.customer.Customer;
import com.ibank.service.CustomerService;

public class CustomerController {
	public static void main(String[] args) {
		Customer customer = new Customer(123456, "Mypass");
		CustomerService service = new CustomerService();
		Scanner scanner = new Scanner(System.in);
		System.out.println("\nPlease Enter Customer Id and Password:");
		Boolean flag = false;
		do {
			long accountNo = scanner.nextLong();
			String pass = scanner.next();
			if (customer.getCustAccountNumer() == accountNo && customer.getPassword().equals(pass)) {
				System.out.println("\nWelcome to the Dashboard");
				flag = false;
			} else {
				System.out.println("\nPlease re-enter your credentials");
				flag = true;
			}
		} while (flag);

		do {
			System.out.println("\nPlease select the option:\n1. Deposit\n2. Withdraw\n3. Transfer\n4. Logout\n");
			int ch = scanner.nextInt();
			switch (ch) {
			case 1: // Deposit
				service.deposit();
				break;
			case 2: // Withdraw
				service.withdraw();
				break;
			case 3:// Transfer
				service.transfer();
				break;
			case 4:// Logout
				service.logout();
				break;
			default:
				System.out.println("Please select correct option\n");
				break;
			}
			//scanner.close();
		} while (true);
	}
}
