/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.funcion_cuadratica;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Funcion_Cuadratica {

    public static void main(String[] args) {
        double a,b,c, x1, x2, d;
        Scanner leer = new Scanner(System.in); 
        System.out.println("Escriba a,b y c de su función cuadratica");
        a = leer.nextDouble();
        b = leer.nextDouble();
        c = leer.nextDouble();
     d = Math.sqrt(Math.pow(b, 2) - 4*a*c);
     if(d>=0){
     x1 = (b*-1 + Math.sqrt(Math.pow(b, 2) - (4*a*c)))/(2*a);
     x2 = (b*-1 - Math.sqrt(Math.pow(b, 2) - (4*a*c)))/(2*a);
        System.out.println("X1 es: " + x1);
        System.out.println("X2 es: " + x2);}
     else{
         System.out.println("Su función no tiene solución");
     }
     }
    }

