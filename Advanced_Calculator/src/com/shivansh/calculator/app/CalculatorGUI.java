package com.shivansh.calculator.app;

import com.shivansh.calculator.engine.CalculatorEngine;
import com.shivansh.calculator.history.HistoryManager;
import com.shivansh.calculator.utils.ExpressionValidator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class CalculatorGUI extends JFrame {
    private JTextField display;
    private final CalculatorEngine engine = new CalculatorEngine();
    private final HistoryManager historyManager = new HistoryManager();

    public CalculatorGUI() {
        setTitle("Advanced Calculator");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel with display and backspace X-style button
        JPanel displayPanel = new JPanel(new BorderLayout());
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        displayPanel.add(display, BorderLayout.CENTER);

        // Backspace button styled like the one in the screenshot
        JButton backBtn = new JButton("✖"); // You can also try "←" or "⌫"
        backBtn.setFont(new Font("Arial", Font.PLAIN, 18));
        backBtn.setToolTipText("Backspace");
        backBtn.setFocusable(false);
        backBtn.setMargin(new Insets(5, 10, 5, 10));
        backBtn.addActionListener(e -> {
            String current = display.getText();
            if (!current.isEmpty()) {
                display.setText(current.substring(0, current.length() - 1));
            }
        });

        displayPanel.add(backBtn, BorderLayout.EAST);
        add(displayPanel, BorderLayout.NORTH);

        // Button grid
        JPanel buttonPanel = new JPanel(new GridLayout(6, 4, 5, 5));
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+",
                "sin", "cos", "tan", "sqrt",
                "log", "^", "(", ")"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.PLAIN, 18));
            btn.addActionListener(this::onButtonClick);
            buttonPanel.add(btn);
        }
        add(buttonPanel, BorderLayout.CENTER);

        // History button at the bottom
        JButton historyBtn = new JButton("Show History");
        historyBtn.addActionListener(e -> showHistory());
        add(historyBtn, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void onButtonClick(ActionEvent e) {
        String command = ((JButton) e.getSource()).getText();

        if ("=".equals(command)) {
            try {
                String expr = display.getText();
                if (!ExpressionValidator.isValidExpression(expr)) {
                    throw new IllegalArgumentException("Empty expression or Invalid input");
                }
                double result = engine.evaluateExpression(expr);
                String entry = expr + " = " + result;
                display.setText(String.valueOf(result));
                historyManager.addEntry(entry);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Message", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            if (command.matches("sin|cos|tan|log|sqrt")) {
                display.setText(display.getText() + command + "(");
            } else {
                display.setText(display.getText() + command);
            }
        }
    }

    private void showHistory() {
        JOptionPane.showMessageDialog(this,
                String.join("\n", historyManager.getHistory()),
                "History", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}
