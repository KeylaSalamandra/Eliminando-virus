package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner leerTeclado = new Scanner(System.in);
        String azul = "\u001B[34m";
        System.out.println(azul + "Tomando decisiones");
        System.out.println("Usted tiene casa propia?");
        Boolean respuesta=leerTeclado.nextBoolean();
        System.out.println("El resultado fue: "+respuesta);
        if (respuesta==true) {
            System.out.println("Felicidades usted tiene casa propia");
        }else{
            System.out.println("Lo sentimos, prontamente tendras casa");
        }






    }
}