/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.shellsort;

/**
 *
 * @author acost
 */
public class ShellSort {


    // Shell Sort con secuencia de Knuth (1, 4, 13, 40, 121...)
    public static void shellSort(String[] arr) {
        int n = arr.length;

        // Calculamos el gap inicial con la secuencia de Knuth
        int gap = 1;
        while (gap < n / 3) {
            gap = gap * 3 + 1; // 1 → 4 → 13 → 40...
        }

        // Reducimos el gap con la fórmula inversa
        while (gap >= 1) {
            for (int i = gap; i < n; i++) {
                String temp = arr[i];
                int j = i;

                // Ordenamos por longitud de la palabra
                while (j >= gap && arr[j - gap].length() > temp.length()) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }
            gap /= 3; // Reducimos el gap
        }
    }

    // Mostramos el arreglo con índices
    public static void mostrarArreglo(String[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("[%d] %-15s (longitud: %d)%n", i, arr[i], arr[i].length());
        }
        System.out.println();
    }

    // Mostramos cada pasada del algoritmo
    public static void shellSortDetallado(String[] arr) {
        int n = arr.length;
        int pasada = 1;

        int gap = 1;
        while (gap < n / 3) {
            gap = gap * 3 + 1;
        }

        while (gap >= 1) {
            System.out.println("--- Pasada " + pasada + " | Gap = " + gap + " ---");

            for (int i = gap; i < n; i++) {
                String temp = arr[i];
                int j = i;

                while (j >= gap && arr[j - gap].length() > temp.length()) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }

            mostrarArreglo(arr);
            gap /= 3;
            pasada++;
        }
    }

    public static void main(String[] args) {
        String[] palabras = {
            "elefante", "sol", "computadora", "río", "mariposa",
            "luz", "programación", "mar", "bicicleta", "té"
        };

        System.out.println("=== Arreglo original ===");
        mostrarArreglo(palabras);

        System.out.println("=== Proceso de ordenamiento ===");
        shellSortDetallado(palabras);

        System.out.println("=== Arreglo ordenado por longitud ===");
        mostrarArreglo(palabras);
    }
}