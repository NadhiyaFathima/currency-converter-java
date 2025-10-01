package com.currencyconverter.service;

import java.util.Map;

public interface RateProvider {
    double getRate(String fromCode, String toCode) throws Exception;
    Map<String, Double> getRates(String baseCurrency) throws Exception;
}
