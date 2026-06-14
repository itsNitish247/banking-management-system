package com.nitish.bankingsystem.util;

public class AccountNumberGenerator {

	public static String generate(Long id) {

		return String.format("100%09d", id);
	}
}
