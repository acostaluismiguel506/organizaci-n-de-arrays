/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quicksort;

import java.util.Random;

/**
 *
 * @author acost
 */
public class QuickSort {


    static Random random = new Random();

    // Clase interna para representar un producto
    static class Producto {
        String nombre;
        double precio;

        Producto(String nombre, double precio) {
            this.nombre = nombre;
            this.precio = precio;
        }

        @Override
        public String toString() {
            return String.format("%-20s $%.2f", nombre, precio);
        }
    }

    // QuickSort con pivote aleatorio
    public static void quickSort(Producto[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);  // Ordena izquierda
            quickSort(arr, pi + 1, high); // Ordena derecha
        }
    }

    // Partición con pivote aleatorio
    public static int partition(Producto[] arr, int low, int high) {
        // Elegimos un pivote aleatorio y lo movemos al final
        int pivotIndex = low + random.nextInt(high - low + 1);
        swap(arr, pivotIndex, high);

        double pivot = arr[high].precio;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].precio < pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    // Intercambio reutilizable
    public static void swap(Producto[] arr, int a, int b) {
        Producto temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    // Mostramos el arreglo con índices
    public static void mostrarArreglo(Producto[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("[%d] %s%n", i, arr[i]);
        }
        System.out.println();
    }

    // QuickSort detallado que muestra cada partición
    public static void quickSortDetallado(Producto[] arr, int low, int high, int nivel) {
        if (low < high) {
            String sangria = "  ".repeat(nivel);
            System.out.println(sangria + ">>> Particionando índices [" + low + " - " + high + "]");

            int pi = partition(arr, low, high);
            System.out.println(sangria + "    Pivote en posición " + pi + ": " + arr[pi]);
            mostrarRango(arr, low, high, sangria);

            quickSortDetallado(arr, low, pi - 1, nivel + 1);
            quickSortDetallado(arr, pi + 1, high, nivel + 1);
        }
    }

    // Muestra solo un rango del arreglo
    public static void mostrarRango(Producto[] arr, int low, int high, String sangria) {
        System.out.print(sangria + "    [ ");
        for (int i = low; i <= high; i++) {
            System.out.printf("$%.0f ", arr[i].precio);
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        Producto[] productos = {
            new Producto("Laptop",        1500.00),
            new Producto("Auriculares",     85.99),
            new Producto("Monitor",        430.50),
            new Producto("Teclado",         45.00),
            new Producto("Mouse",           25.99),
            new Producto("Webcam",          110.00),
            new Producto("Disco Externo",   200.75),
            new Producto("Tablet",          320.00)
        };

        System.out.println("=== Arreglo original ===");
        mostrarArreglo(productos);

        System.out.println("=== Proceso de particiones ===");
        quickSortDetallado(productos, 0, productos.length - 1, 0);

        System.out.println("\n=== Arreglo ordenado por precio ===");
        mostrarArreglo(productos);
    }
}