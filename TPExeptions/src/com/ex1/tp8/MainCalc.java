package com.ex1.tp8;

import java.util.Scanner;

public class MainCalc {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Calculatrice interactive ===");
        System.out.println("Opérations disponibles : add, sub, mul, div, mod, pow, sqrt, quit");

        while (true) {
            try {
                System.out.print("\nEntrez l’opération : ");
                String op = sc.next().toLowerCase();

                if (op.equals("quit")) break;

                double a = 0, b = 0;
                if (op.equals("sqrt")) {
                    System.out.print("Nombre : ");
                    a = InputParser.parseDouble(sc.next());
                    System.out.println("Résultat = " + calc.sqrt(a));
                } else {
                    System.out.print("a = ");
                    a = InputParser.parseDouble(sc.next());
                    System.out.print("b = ");
                    b = InputParser.parseDouble(sc.next());

                    switch (op) {
                        case "add" -> System.out.println("Résultat = " + calc.add(a, b));
                        case "sub" -> System.out.println("Résultat = " + calc.sub(a, b));
                        case "mul" -> System.out.println("Résultat = " + calc.mul(a, b));
                        case "div" -> System.out.println("Résultat = " + calc.div(a, b));
                        case "mod" -> System.out.println("Résultat = " + calc.mod(a, b));
                        case "pow" -> System.out.println("Résultat = " + calc.pow(a, b));
                        default -> System.out.println("Opération inconnue !");
                    }
                }

            } catch (CalculatorException ex) {
                System.err.println("Erreur : " + ex.getMessage());
            }
        }

        System.out.println("Fin du programme.");
    }
}
