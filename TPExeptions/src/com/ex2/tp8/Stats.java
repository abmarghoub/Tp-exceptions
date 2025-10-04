package com.ex2.tp8;


import java.util.*;

public class Stats {
    public static void printStats(List<Integer> nums) {
        if (nums.isEmpty()) {
            System.out.println("Aucun nombre lu.");
            return;
        }

        int sum = 0;
        int min = nums.get(0);
        int max = nums.get(0);

        for (int n : nums) {
            sum += n;
            if (n < min) min = n;
            if (n > max) max = n;
        }

        double avg = sum / (double) nums.size();

        System.out.println("Statistiques :");
        System.out.println(" Somme = " + sum);
        System.out.println(" Moyenne = " + avg);
        System.out.println(" Min = " + min);
        System.out.println(" Max = " + max);
    }
}

