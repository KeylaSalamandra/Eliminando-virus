package org.example;

import java.util.Scanner;

public class Tres {
    public static void main(String[] args) {
    Integer edad;
        Scanner leerTeclado=new Scanner(System.in);
        System.out.println("Digita tu edad");
        edad=leerTeclado.nextInt();
        if (edad>=18){
            System.out.println("Bienvenido");
        }else{
            System.out.println("Lo siento no puedes entrar");
        }
    }
}
