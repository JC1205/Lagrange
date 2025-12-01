/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

/**
 *
 * @author jpdl2
 */
public class Interpolacion {

    public void despliegaPuntos(double puntos[][], int n) {
        System.out.println("Tabla de puntos:");
        for (int i = 0; i <= n; i++) {
            System.out.printf("x = %.6f   y = %.6f%n", puntos[i][0], puntos[i][1]);
        }
    }

    public double interpolacionLagrange(double puntos[][], int n, double x) {
        double resultado = 0;

        for (int i = 0; i <= n; i++) {
            resultado += puntos[i][1] * multiplicatoria(i, puntos, n, x);
        }

        return resultado;
    }

    public double multiplicatoria(int i, double puntos[][], int n, double x) {
        double producto = 1;

        for (int j = 0; j <= n; j++) {
            if (i != j) {
                producto *= (x - puntos[j][0]) / (puntos[i][0] - puntos[j][0]);
            }
        }

        return producto;
    }
}