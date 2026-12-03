/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.conversionfechas;

import java.util.Scanner;
import java.time.LocalDate;

public class ConversionFechas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa una fecha (YYYY-MM-DD): ");
        LocalDate fecha = LocalDate.parse(entrada.nextLine());

        System.out.println("Una semana despues: " + fecha.plusWeeks(1));
        System.out.println("Un mes antes: " + fecha.minusMonths(1));
    }
}