package com.currencyconverter.model;


import java.time.LocalDateTime;

public class ConversionResult {
    private final double originalAmount;
    private final Currency fromCurrency;
    private final Currency toCurrency;
    private final double convertedAmount;
    private final double exchangeRate;
    private final LocalDateTime conversionTime;

    public ConversionResult(double originalAmount, Currency fromCurrency, Currency toCurrency,
                            double convertedAmount, double exchangeRate, LocalDateTime conversionTime) {
        this.originalAmount = originalAmount;
        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
        this.convertedAmount = convertedAmount;
        this.exchangeRate = exchangeRate;
        this.conversionTime = conversionTime;
    }

    public double getOriginalAmount() { return originalAmount; }
    public Currency getFromCurrency() { return fromCurrency; }
    public Currency getToCurrency() { return toCurrency; }
    public double getConvertedAmount() { return convertedAmount; }
    public double getExchangeRate() { return exchangeRate; }
    public LocalDateTime getConversionTime() { return conversionTime; }
}

