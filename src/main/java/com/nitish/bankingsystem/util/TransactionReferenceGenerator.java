package com.nitish.bankingsystem.util;

public class TransactionReferenceGenerator {

    public static String generate(Long id) {

        return String.format(
                "TXN%010d",
                id
        );
    }
}