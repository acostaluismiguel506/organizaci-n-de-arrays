/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mergesort;

/**
 *
 * @author acost
 */
public class MergeSort {


    // Clase interna para representar un estudiante
    static class Estudiante {
        String nombre;
        String carrera;
        double promedio;

        Estudiante(String nombre, String carrera, double promedio) {
            this.nombre = nombre;
            this.carrera = carrera;
            this.promedio = promedio;
        }

        @Override
        public String toString() {
            return String.format("%-20s | %-25s | Promedio: %.1f", nombre, carrera, promedio);
        }
    }

    // Método principal MergeSort
    public static void mergeSort(Estudiante[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            // Ordenar mitad izquierda
            mergeSort(arr, left, mid);
            // Ordenar mitad derecha
            mergeSort(arr, mid + 1, right);
            // Combinar mitades
            merge(arr, left, mid, right);
        }
    }

    // Método para combinar (orden descendente por promedio)
    public static void merge(Estudiante[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Estudiante[] L = new Estudiante[n1];
        Estudiante[] R = new Estudiante[n2];

        // Copiar datos a arreglos temporales
        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        // Mezclar en orden descendente (mayor promedio primero)
        while (i < n1 && j < n2) {
            if (L[i].promedio >= R[j].promedio) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        // Copiar elementos restantes
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // Mostrar arreglo con posición de ranking
    public static void mostrarArreglo(Estudiante[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("#%-3d %s%n", i + 1, arr[i]);
        }
        System.out.println();
    }

    // MergeSort detallado que muestra cada fusión
    public static void mergeSortDetallado(Estudiante[] arr, int left, int right, int nivel) {
        if (left < right) {
            int mid = (left + right) / 2;
            String sangria = "  ".repeat(nivel);

            System.out.println(sangria + ">>> Dividiendo índices [" + left + " - " + right + "]");
            System.out.println(sangria + "    Mitad izquierda: [" + left + " - " + mid + "]");
            System.out.println(sangria + "    Mitad derecha:   [" + (mid + 1) + " - " + right + "]");

            mergeSortDetallado(arr, left, mid, nivel + 1);
            mergeSortDetallado(arr, mid + 1, right, nivel + 1);

            merge(arr, left, mid, right);

            System.out.println(sangria + "<<< Fusión completada [" + left + " - " + right + "]:");
            mostrarRango(arr, left, right, sangria);
        }
    }

    // Muestra solo un rango del arreglo
    public static void mostrarRango(Estudiante[] arr, int left, int right, String sangria) {
        for (int i = left; i <= right; i++) {
            System.out.printf("%s    [%d] %.1f - %s%n", sangria, i, arr[i].promedio, arr[i].nombre);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Estudiante[] estudiantes = {
            new Estudiante("Ana García",      "Ingeniería de Sistemas",  8.7),
            new Estudiante("Carlos López",    "Medicina",                9.2),
            new Estudiante("María Torres",    "Derecho",                 7.5),
            new Estudiante("Luis Martínez",   "Arquitectura",            8.1),
            new Estudiante("Sofía Ramírez",   "Psicología",              9.5),
            new Estudiante("Diego Herrera",   "Administración",          7.8),
            new Estudiante("Valentina Cruz",  "Ingeniería Civil",        8.9),
            new Estudiante("Andrés Mora",     "Contabilidad",            6.4)
        };

        System.out.println("=== Lista original ===");
        mostrarArreglo(estudiantes);

        System.out.println("=== Proceso de divisiones y fusiones ===");
        mergeSortDetallado(estudiantes, 0, estudiantes.length - 1, 0);

        System.out.println("=== Ranking final por promedio ===");
        mostrarArreglo(estudiantes);
    }
}
