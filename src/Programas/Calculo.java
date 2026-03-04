/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Programas;

import java.util.Scanner;

/**
 *
 * @author LUIGUI
 */
public class Calculo {
    
    public static void main(String[] args) {
        String empleado;
        double ingreso,gasto,ahorrom,ahorroa;
        Scanner lectura=new Scanner(System.in);
        System.out.println("Ingresar nombre del empleado: ");
        empleado=lectura.next();
        System.out.println("Ingreso economico: ");
        ingreso=lectura.nextDouble();
        System.out.println("Gasto economico: ");
        gasto=lectura.nextDouble();
        
        ahorrom=ingreso-gasto;
        ahorroa=ahorrom*12;
        
        System.out.println("Ahorro mensual: "+ahorrom);
        System.out.println("Ahorro anual: "+ahorroa);
        
    }
}
