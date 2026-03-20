/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.radixsort;

/**
 *
 * @author acost
 */
public class RadixSort {


    // Método principal
    public static void ordenarRadix(int[] arreglo) {
        int maximo = encontrarMaximo(arreglo);

        int posicion = 1;
        while (maximo / posicion > 0) {
            ordenarPorDigito(arreglo, posicion);
            posicion *= 10;
        }
    }

    // Encontrar el valor máximo
    public static int encontrarMaximo(int[] arreglo) {
        int max = arreglo[0];
        for (int i = 1; i < arreglo.length; i++) {
            if (arreglo[i] > max) {
                max = arreglo[i];
            }
        }
        return max;
    }

    // Ordenar según el dígito (tipo Counting Sort)
    public static void ordenarPorDigito(int[] arreglo, int posicion) {
        int tamaño = arreglo.length;
        int[] resultado = new int[tamaño];
        int[] frecuencia = new int[10];

        // Contar frecuencia de dígitos
        for (int i = 0; i < tamaño; i++) {
            int digito = (arreglo[i] / posicion) % 10;
            frecuencia[digito]++;
        }

        // Convertir a posiciones acumuladas
        for (int i = 1; i < 10; i++) {
            frecuencia[i] += frecuencia[i - 1];
        }

        // Construir arreglo ordenado (de atrás hacia adelante)
        for (int i = tamaño - 1; i >= 0; i--) {
            int digito = (arreglo[i] / posicion) % 10;
            resultado[frecuencia[digito] - 1] = arreglo[i];
            frecuencia[digito]--;
        }

        // Copiar al original
        for (int i = 0; i < tamaño; i++) {
            arreglo[i] = resultado[i];
        }
    }

    // Imprimir arreglo
    public static void imprimir(int[] arreglo) {
        for (int num : arreglo) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] datos = {329, 457, 657, 839, 436, 720, 355};

        System.out.println("Antes de ordenar:");
        imprimir(datos);

        ordenarRadix(datos);

        System.out.println("Después de ordenar:");
        imprimir(datos);
    }
}