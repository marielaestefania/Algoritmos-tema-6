/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.manipulaciontexto;

import java.util.Scanner;

public class ManipulacionTexto {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingresa un texto:");
        String texto = entrada.nextLine();

        String[] palabras = texto.toLowerCase().split("[\\s.,;:!?]+");
        int contador = 0;

        for (int i = 0; i < palabras.length; i++) {
            if (palabras[i].equals("ingeniería")) {
                contador++;
            }
        }

        System.out.println("La palabra ingeniería aparece " 
                + contador + " veces");
    }
}