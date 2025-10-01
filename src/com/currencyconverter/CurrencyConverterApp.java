package com.currencyconverter;

import com.currencyconverter.controller.MainController;
import com.currencyconverter.service.RateProvider;
import com.currencyconverter.service.StaticRateProvider;

import javax.swing.*;

public class CurrencyConverterApp {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            RateProvider provider = new StaticRateProvider();
            new MainController(provider);
        });
    }
}
