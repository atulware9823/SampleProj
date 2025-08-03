package com.learn;

import java.util.Iterator;

public class CharRange {

	public static void main(String[] args) {
		System.out.println("Min range of char: " + (int)Character.MIN_VALUE);
		System.out.println("Max range of char: " + (int)Character.MAX_VALUE);
		for (int i = 0; i <= 65535; i++) {
			System.out.println("\n " + i + ":" + (char) i);
		}
	}

}
