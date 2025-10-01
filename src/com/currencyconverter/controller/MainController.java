package com.currencyconverter.controller;

import com.currencyconverter.model.ConversionResult;
import com.currencyconverter.model.Currency;
import com.currencyconverter.service.CurrencyConverterService;
import com.currencyconverter.service.RateProvider;
import com.currencyconverter.ui.MainWindow;
import com.currencyconverter.util.ValidationUtil;

import javax.swing.*;
import java.util.List;
import java.util.stream.Collectors;

public class MainController {
    private final MainWindow view;
    private final CurrencyConverterService service;

    public MainController(RateProvider provider) {
        this.service = new CurrencyConverterService(provider);
        this.view = new MainWindow();
        initializeView();
        addListeners();
        view.setVisible(true);
    }

    private void initializeView() {
        List<Currency> supported = service.getSupportedCurrencies();
        List<String> codes = supported.stream().map(Currency::getCode).collect(Collectors.toList());
        view.populateCurrencyDropdowns(codes);
        view.setDefaultCurrencies("USD", "INR");
    }

    private void addListeners() {
        view.convertButton.addActionListener(e -> performConversion());
    }

    private void performConversion() {
        String amountText = view.amountField.getText();
        String from = (String) view.fromCurrencyCombo.getSelectedItem();
        String to = (String) view.toCurrencyCombo.getSelectedItem();

        if (!ValidationUtil.isValidAmount(amountText)) {
            JOptionPane.showMessageDialog(view, "Enter a valid non-negative number", "Invalid input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double amount = Double.parseDouble(amountText);
        try {
            ConversionResult res = service.convert(amount, from, to);
            String txt = String.format("%.2f %s = %.2f %s (rate=%.6f)",
                res.getOriginalAmount(), res.getFromCurrency().getCode(),
                res.getConvertedAmount(), res.getToCurrency().getCode(),
                res.getExchangeRate());
            view.resultLabel.setText("Result: " + txt);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Conversion failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
