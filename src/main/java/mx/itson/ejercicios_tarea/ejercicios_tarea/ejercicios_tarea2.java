/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.ejercicios_tarea.ejercicios_tarea;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/**
 *
 * @author alumnog
 */
public class ejercicios_tarea2 {
    

    public static void main(String[] args) {
        Random random = new Random();
        ArrayList<Integer> numeros = new ArrayList<>();

        // Generar 10 números aleatorios del 1 al 100
        for (int i = 0; i < 10; i++) {
            numeros.add(random.nextInt(100) + 1);
        }

        // Mostrar la lista
        System.out.println("Lista de números generados:");
        for (int num : numeros) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Calcular promedio
        double suma = 0;
        for (int num : numeros) {
            suma += num;
        }
        double promedio = suma / numeros.size();
        System.out.printf("Promedio: %.2f%n", promedio);

        // Contar números primos
        int contadorPrimos = 0;
        for (int num : numeros) {
            if (esPrimo(num)) {
                contadorPrimos++;
            }
        }
        System.out.println("Cantidad de números primos: " + contadorPrimos);

        // Contar números pares
        int contadorPares = 0;
        for (int num : numeros) {
            if (num % 2 == 0) {
                contadorPares++;
            }
        }
        System.out.println("Cantidad de números pares: " + contadorPares);

        // Número mayor y menor con Collections
        int mayor = Collections.max(numeros);
        int menor = Collections.min(numeros);
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
    }

    // Función para verificar si un número es primo
    public static boolean esPrimo(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}

