package com.ex1.tp8;

public class InputParser {
    public static double parseDouble(String s) throws CalculatorException {
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException ex) {
            throw new CalculatorException("Entrée invalide : " + s);
        }
    }
}
