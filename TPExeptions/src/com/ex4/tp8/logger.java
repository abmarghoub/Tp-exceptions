package com.ex4.tp8;

import java.io.FileWriter;
import java.io.IOException;

public class logger {

    public void division(int a, int b) {
        try {
            int resultat = a / b;
            System.out.println("Résultat : " + resultat);
        } catch (ArithmeticException e) {
            // Écriture de l'erreur dans error.log
            try (FileWriter fw = new FileWriter("error.log", true)) {
                fw.write("Erreur arithmétique : " + e.getMessage() + "\n");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    public void lectureFichier(String filename) {
        try {
            // Simule lecture d'un fichier (exemple)
            throw new IOException("Impossible de lire le fichier " + filename);
        } catch (IOException e) {
            try (FileWriter fw = new FileWriter("error.log", true)) {
                fw.write("Erreur de fichier : " + e.getMessage() + "\n");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        logger logger = new logger();
        logger.division(10, 0); // va provoquer ArithmeticException
        logger.lectureFichier("monfichier.txt"); // va provoquer IOException
    }
}