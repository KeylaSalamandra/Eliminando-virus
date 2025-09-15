package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String verde="\u001B[32m";
        System.out.println("Sistema Integrado de Transporte de Valle de Aburra");
        System.out.println("*****************************************************");

        Scanner leerTeclado = new Scanner(System.in);

        String nombreUsuario;
        String ciudad;
        Integer estratoSocioEconomico;
        String estacionMetro;

        System.out.println("¿Cual es tu nombre?");
        nombreUsuario=leerTeclado.nextLine();

        System.out.println("¿Donde vives?");
        ciudad=leerTeclado.nextLine();

        System.out.println("cual es tu estrato socioeconomico");
        estratoSocioEconomico=leerTeclado.nextInt();

        System.out.println("¿Que estacion de metro te queda cerca");
        estacionMetro=leerTeclado.nextLine();

        if (estratoSocioEconomico==1){
            Integer pasajeDiario;
            Integer pasajeSemanales;

            System.out.println("Cuanto cuesta tu pasaje");
            pasajeDiario=leerTeclado.nextInt();

            System.out.println("Cuanto te gastas en la semana en pasajes");
            pasajeSemanales=leerTeclado.nextInt();

            if (pasajeSemanales>25000){
                System.out.println("felicidades tienes un bono de 20000");

            } else {
                System.out.println("felicidades tienes un bono de 12500");

            }
        }
        else {
            System.out.println("lastimosamente no eres beneficiario del subsisdio de transporte");
        }

    }
}