package com.nitish.bankingsystem.util;



public class CustomerNumberGenerator {

    public static String generate(long id) {
        return String.format(
                "CUS2026%05d",
                id
        );
    }
}
