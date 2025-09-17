/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.itson.ejercicios_tarea.ejercicios_tarea;

import java.util.Scanner;

/**
 *
 * @author alumnog
 */
public class Ejercicios_tarea {

    public static void main(String[] args) {
        System.out.println("Ingrese un texto: ");
        Scanner scanner = new Scanner(System.in);

        String texto = scanner.nextLine();
        String textoOriginal = "";
        String textoVolteado = "";

        for (char l : texto.toCharArray()) {
            if (String.valueOf(l).equals(" ")) {
                continue;
            } else {
                textoOriginal += l;
                textoVolteado = l + textoVolteado; 
            }
        }

        if (textoVolteado.equalsIgnoreCase(textoOriginal)) {
            System.out.println("\nEl texto \"" + texto + "\" es un palíndromo.");
        } else {
            System.out.println("\nEl texto \"" + texto + "\" NO es un palíndromo.");
        }

        scanner.close();
    }
}
                
                
        
       
    

