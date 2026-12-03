/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.convertirnombres;

import java.util.Scanner;

public class ConvertirNombres {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nombre;

        do {
            System.out.print("Ingresa tu nombre completo o escribe salir: ");
            nombre = entrada.nextLine();

            if (!nombre.equals("salir")) {
                System.out.println("Nombre en mayusculas: " + nombre.toUpperCase());
            }

        } while (!nombre.equals("salir"));

        System.out.println("Programa terminado");
    }
}
