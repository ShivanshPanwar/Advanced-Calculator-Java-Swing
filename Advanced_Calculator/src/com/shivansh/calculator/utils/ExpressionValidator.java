package com.shivansh.calculator.utils;

public class ExpressionValidator {
    public static boolean isValidExpression(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            return false;
        }

        // Basic parenthesis balance check
        int balance = 0;
        for (char c : expression.toCharArray()) {
            if (c == '(') balance++;
            else if (c == ')') balance--;
            if (balance < 0) return false;
        }
        if (balance != 0) return false;

        // Allow valid characters including letters for functions
        return expression.matches("[a-zA-Z0-9+\\-*/^().\\s]*");
    }
}
