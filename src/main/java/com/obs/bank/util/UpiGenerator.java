package com.obs.bank.util;

public class UpiGenerator {
    public static String fromName(String name) {
        return name.toLowerCase().replaceAll("[0-9]", "") + "@bank";
    }
}