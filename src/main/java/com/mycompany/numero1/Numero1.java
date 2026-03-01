/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.numero1;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Numero1 {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        
        
     System.out.print("Ingrese el numero de respuestas correctas: ");
        int correctas = sc.nextInt();
        
        System.out.print("Ingrese el numero de respuestas incorrectas: ");
        int incorrectas = sc.nextInt();
        
        System.out.print("Ingrese el numero de respuestas en blanco: ");
        int blanco = sc.nextInt();
        
        int puntajeFinal = (correctas * 4) + (incorrectas * -1) + (blanco * 0);
        
        System.out.println("El puntaje final es: " + puntajeFinal);
        
       
    }
}
