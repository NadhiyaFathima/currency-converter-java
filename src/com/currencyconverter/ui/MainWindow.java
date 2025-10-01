package com.currencyconverter.ui;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    public final JTextField amountField = new JTextField(12);
    public final JComboBox<String> fromCurrencyCombo = new JComboBox<>();
    public final JComboBox<String> toCurrencyCombo = new JComboBox<>();
    public final JButton convertButton = new JButton("Convert");
    public final JLabel resultLabel = new JLabel("Result: ");

    public MainWindow() {
        super("Currency Converter - OOP Microproject");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initLayout();
        pack();
        setLocationRelativeTo(null);
    }

    private void initLayout() {
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6,6,6,6);
        gbc.gridx = 0; gbc.gridy = 0; p.add(new JLabel("Amount:"), gbc);
        gbc.gridx = 1; p.add(amountField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; p.add(new JLabel("From:"), gbc);
        gbc.gridx = 1; p.add(fromCurrencyCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 2; p.add(new JLabel("To:"), gbc);
        gbc.gridx = 1; p.add(toCurrencyCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; p.add(convertButton, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; p.add(resultLabel, gbc);

        add(p, BorderLayout.CENTER);
    }

    public void populateCurrencyDropdowns(java.util.List<String> codes) {
        DefaultComboBoxModel<String> fromModel = new DefaultComboBoxModel<>();
        DefaultComboBoxModel<String> toModel   = new DefaultComboBoxModel<>();
        for (String c : codes) {
            fromModel.addElement(c);
            toModel.addElement(c);
        }
        fromCurrencyCombo.setModel(fromModel);
        toCurrencyCombo.setModel(toModel);
    }

    public void setDefaultCurrencies(String from, String to) {
        fromCurrencyCombo.setSelectedItem(from);
        toCurrencyCombo.setSelectedItem(to);
    }
}
