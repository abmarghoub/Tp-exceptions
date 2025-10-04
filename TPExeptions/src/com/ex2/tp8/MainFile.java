package com.ex2.tp8;

import java.util.*;

/**
 * Programme de test pour FileUtil.readNumbers.
 */
public class MainFile {
    public static void main(String[] args) {
        // Appel de la méthode de lecture sur "numbers.txt"
        List<Integer> nums = FileUtil.readNumbers("numbers.txt");

        // Affichage simple du résultat
        System.out.println("Nombres lus : " + nums);
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez le chemin du fichier : ");
        String path = sc.nextLine();

        List<Integer> num = FileUtil.readNumbers(path);

        System.out.println("Nombres lus : " + num);

        // Calcul des stats
        Stats.printStats(num);

        // Démo : tableau brut
        int[] arr = FileUtil.readNumbersArray(path);
        System.out.println("Tableau brut : " + Arrays.toString(arr));
    }
    
}