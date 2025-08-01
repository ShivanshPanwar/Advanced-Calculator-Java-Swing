package com.shivansh.calculator.engine;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import net.objecthunter.exp4j.function.Function;

public class CalculatorEngine {

    public double evaluateExpression(String expression) {
        // Remove spaces
        expression = expression.replaceAll("\\s+", "");

        // Convert trig functions to degree-based versions
        expression = expression.replaceAll("sin\\(", "sinr(")
                               .replaceAll("cos\\(", "cosr(")
                               .replaceAll("tan\\(", "tanr(");

        // Define custom degree-based functions
        Function sinr = new Function("sinr", 1) {
            @Override
            public double apply(double... args) {
                return Math.sin(Math.toRadians(args[0]));
            }
        };

        Function cosr = new Function("cosr", 1) {
            @Override
            public double apply(double... args) {
                return Math.cos(Math.toRadians(args[0]));
            }
        };

        Function tanr = new Function("tanr", 1) {
            @Override
            public double apply(double... args) {
                return Math.tan(Math.toRadians(args[0]));
            }
        };

        Expression exp = new ExpressionBuilder(expression)
                .functions(sinr, cosr, tanr)
                .build();

        return exp.evaluate();
    }
}
