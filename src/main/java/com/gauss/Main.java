package com.gauss;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Método de Gauss-Jordan ===");
        System.out.print("Número de incógnitas: ");
        int n = sc.nextInt();

        double[][] matriz = new double[n][n + 1];

        System.out.println("\nIngrese los coeficientes:");
        for (int i = 0; i < n; i++) {
            System.out.println("Ecuación " + (i + 1));
            for (int j = 0; j < n + 1; j++) {
                matriz[i][j] = sc.nextDouble();
            }
        }

        double[] sol = GaussJordan.resolver(matriz);

        System.out.println("\n=== Soluciones ===");
        for (int i = 0; i < sol.length; i++) {
            System.out.println("x" + (i + 1) + " = " + sol[i]);
        }

        sc.close();
    }
}
