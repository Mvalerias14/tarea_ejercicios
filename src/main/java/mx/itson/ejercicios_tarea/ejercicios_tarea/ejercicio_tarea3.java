/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.ejercicios_tarea.ejercicios_tarea;

import java.util.Scanner;

/**
 *
 * @author alumnog
 */
public class ejercicio_tarea3 {
    
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Apellido Paterno: ");
        String paterno = sc.nextLine().toUpperCase();

        System.out.print("Apellido Materno: ");
        String materno = sc.nextLine().toUpperCase();

        System.out.print("Primer Nombre: ");
        String nombre = sc.nextLine().toUpperCase();

        System.out.print("Año de nacimiento (ejemplo 1991): ");
        int anio = sc.nextInt();

        System.out.print("Mes de nacimiento (ejemplo 4 ó 12): ");
        int mes = sc.nextInt();

        System.out.print("Día de nacimiento (ejemplo 7 ó 25): ");
        int dia = sc.nextInt();

        // --- Generar RFC ---
        // 1. Primera letra y primera vocal del apellido paterno
        char l1 = paterno.charAt(0);
        char l2 = paterno.replaceAll("[^AEIOU]", "X").charAt(1); // primera vocal interna o X

        // 2. Primera letra del apellido materno
        char l3 = materno.charAt(0);

        // 3. Primera letra del nombre
        char l4 = nombre.charAt(0);

        // 4. Fecha de nacimiento en formato AAMMDD
        String fecha = String.format("%02d%02d%02d", anio % 100, mes, dia);

        // RFC final
        String rfc = "" + l1 + l2 + l3 + l4 + fecha;

        System.out.println("\nRFC Generado: " + rfc);
    }
}
