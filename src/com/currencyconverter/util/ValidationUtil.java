package com.currencyconverter.util;

public class ValidationUtil {
    public static boolean isValidAmount(String s) {
        if (s == null) return false;
        s = s.trim();
        try {
            double v = Double.parseDouble(s);
            return Double.isFinite(v) && v >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
