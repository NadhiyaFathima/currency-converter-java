package com.currencyconverter.service;

import com.currencyconverter.model.ConversionResult;
import com.currencyconverter.model.Currency;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CurrencyConverterService {
    private final RateProvider rateProvider;

    public CurrencyConverterService(RateProvider rateProvider) {
        this.rateProvider = rateProvider;
    }

    public List<Currency> getSupportedCurrencies() {
        List<Currency> list = new ArrayList<>();
        list.add(new Currency("USD","US Dollar","$"));
        list.add(new Currency("INR","Indian Rupee","₹"));
        list.add(new Currency("EUR","Euro","€"));
        list.add(new Currency("GBP","British Pound","£"));
        list.add(new Currency("JPY","Japanese Yen","¥"));
        return list;
    }

    public ConversionResult convert(double amount, String fromCode, String toCode) throws Exception {
        double rate = rateProvider.getRate(fromCode.toUpperCase(), toCode.toUpperCase());
        double converted = amount * rate;
        Currency from = getCurrencyByCode(fromCode);
        Currency to   = getCurrencyByCode(toCode);
        return new ConversionResult(amount, from, to, converted, rate, LocalDateTime.now());
    }

    private Currency getCurrencyByCode(String code) {
        for (Currency c : getSupportedCurrencies()) {
            if (c.getCode().equalsIgnoreCase(code)) return c;
        }
        return new Currency(code, code, "");
    }
}
