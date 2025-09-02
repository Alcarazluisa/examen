package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner leerTeclado = new Scanner(System.in);
        String nombreCliente;
        String direccionCliente;
        Integer telefonoCliente;
        Integer numeroTelefonico;
        Integer estratoSocioEconomico;
        String verde = "\u001B[32m";


        System.out.println(verde + "***Bienvenido a epm***");
        System.out.println("Cual es tu nombre👩");
        nombreCliente = leerTeclado.nextLine();

        System.out.println("Cual es tu direccion🏠");
        direccionCliente = leerTeclado.nextLine();

        System.out.println("Cual es tu telefono☎");
        telefonoCliente = leerTeclado.nextInt();

        System.out.println("Cual es tu estrato socioeconomico📏");
        estratoSocioEconomico= leerTeclado.nextInt();

        if (estratoSocioEconomico==1){
            System.out.println("BIENVENIDO");
            System.out.println("Tienes un descuento de un 50%");
        }
        else if (estratoSocioEconomico==2) {
            System.out.println("Tienes un descuento de un 25%");
        }
        else if (estratoSocioEconomico==3) {
            System.out.println("Tienes un descuento de un 10%");
        }
        else{
            System.out.println("Lo siento no tienes descuento");

        }


    }
}
