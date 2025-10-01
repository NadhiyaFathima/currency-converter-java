package com.currencyconverter.service;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class StaticRateProvider implements RateProvider {
    private final Map<String, Double> usdPerCurrency = new HashMap<>();

    public StaticRateProvider() {
        usdPerCurrency.put("USD", 1.0);
        usdPerCurrency.put("INR", 83.50);
        usdPerCurrency.put("EUR", 0.92);
        usdPerCurrency.put("GBP", 0.78);
        usdPerCurrency.put("JPY", 157.0);
    }

    @Override
    public double getRate(String fromCode, String toCode) throws Exception {
        if (fromCode.equalsIgnoreCase(toCode)) return 1.0;
        Double from = usdPerCurrency.get(fromCode.toUpperCase());
        Double to   = usdPerCurrency.get(toCode.toUpperCase());
        if (from == null || to == null) throw new IllegalArgumentException("Unsupported currency code");
        return to / from;
    }

    @Override
    public Map<String, Double> getRates(String baseCurrency) {
        Map<String, Double> out = new HashMap<>();
        usdPerCurrency.forEach((code, usdRate) -> {
            try {
                out.put(code, getRate(baseCurrency, code));
            } catch (Exception e) {
                // ignore
            }
        });
        return Collections.unmodifiableMap(out);
    }
}
