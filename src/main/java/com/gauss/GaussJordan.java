package com.gauss;

public class GaussJordan {

    public static double[] resolver(double[][] matriz) {

        int n = matriz.length;

        for (int i = 0; i < n; i++) {
            double pivote = matriz[i][i];
            if (pivote == 0) {
                throw new IllegalArgumentException("Pivote cero en la fila " + (i + 1));
            }
            for (int j = 0; j < n + 1; j++) {
                matriz[i][j] /= pivote;
            }
            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = matriz[k][i];
                    for (int j = 0; j < n + 1; j++) {
                        matriz[k][j] -= factor * matriz[i][j];
                    }
                }
            }
        }

        double[] soluciones = new double[n];
        for (int i = 0; i < n; i++) {
            soluciones[i] = matriz[i][n];
        }

        return soluciones;
    }
}
