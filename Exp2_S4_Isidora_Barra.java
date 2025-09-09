/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exp2_s4_isidora_barra;

/**
 *
 * @author isiba
 */
import java.util.Scanner;
public class Exp2_S4_Isidora_Barra {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //System.out.println("");
        boolean seguirComprando = true;
        String tarifa = "";
        int precioBruto = 0;
        double descuento = 1;
        double total = 0; 
        Scanner sc = new Scanner (System.in);
        for(int i = 0; i < 1; i++){ // mostrar el menu 1 vez
            System.out.println("•°•°•°•°MENU°•°•°•°•\n1. Comprar entrada.\n2.Salir.\nPorfavor ingrese una opcion:"); 
            //VALIDACION OPCION 
            int opcion = 0;
            while(true){
                    System.out.println("Ingrese una opcion:");
                    opcion = sc.nextInt();
                    if(opcion == 1 || opcion == 2){// opcion valida 1 o 2
                        break;
                    } else {// mantener
                        System.out.println("Opcion invalida. Intente nuevamente.");
                    }
                }
            if (opcion ==2){ // salir
                seguirComprando = false;
            }
            //INICIO COMPRA
            while(seguirComprando){ 
                String zona = "";
                
                System.out.println("◤ UBICACION ◥\n1.- Zona A : $30000\n2.- Zona B : $25000\n3.- Zona C : $20000\n4.- Zona D : $15000");
                //VALIDACION ZONA
                int opcionZona = 0; 
                while(true){
                    System.out.println("Ingrese una zona:");
                    opcionZona = sc.nextInt();
                    if(opcionZona >= 1 && opcionZona <= 4){ //si zona esta entre 1 y 4, fuera de bucle
                        break; 
                    } else {
                        System.out.println("Zona invalida. Intente nuevamente."); //fuera de rango, iteracion
                    }
                }
                //VALIDACION EDAD
                int edad = 0; 
                while(true){
                    System.out.println("Ingrese su edad:");
                    edad = sc.nextInt();
                    if(edad >= 0 && edad <= 120){// edad valida, salir del bucle
                        break;
                    } else {// mantener
                        System.out.println("Edad invalida. Intente nuevamente.");
                    }
                }
                //ASIGNACION TARIFAS Y DESCUENTOS
                if (edad < 26){ // 0 - 25 
                    tarifa = "Estudiante";
                    descuento = 0.10; 

                }
                else if (edad > 59){ //60 a 120 
                    tarifa = "Tercera edad";
                    descuento = 0.15;
                }
                else{
                    tarifa = "No aplica";
                    descuento = 0;
                }
                //ASIGNACION ZONAS , PRECIO BASE Y TOTAL
                switch (opcionZona){
                    case 1:
                        zona = "Zona A"; //asignacion de string para resumen de la compra
                        precioBruto = 30000;
                        total = precioBruto - (precioBruto * descuento); // calculo precio final (desacontar % de descuento
                        break;
                    case 2:
                        zona = "Zona B";
                        precioBruto = 25000;
                        total = precioBruto - (precioBruto * descuento);
                        break;
                    case 3:
                        zona = "Zona C";
                        precioBruto = 20000;
                        total = precioBruto - (precioBruto * descuento);
                        break;
                    case 4: 
                        zona = "Zona D";
                        precioBruto = 15000;
                        total = precioBruto - (precioBruto * descuento);
                        break; 
                }
                //RESUMEN COMPRA
                if (seguirComprando){
                    System.out.println("RESUMEN DE COMPRA");
                    System.out.println("Ubicacion: "+ zona);
                    System.out.println("Tarifa: "+ tarifa);
                    System.out.println("Precio base: $" + precioBruto);
                    System.out.println("Descuento aplicado: "+ (descuento * 100)+ "%");
                    System.out.println("Total a pagar: $" + String.format("%.0f",total));
                    // NUEVA COMPRA
                    System.out.println("•°•°•°•°MENU°•°•°•°•\n1. Comprar entrada.\n2.Salir.\nPorfavor ingrese una opcion:");
                    int otra = sc.nextInt();
                    if (otra == 2){
                        seguirComprando = false; // fuera de while
                    }
                  
                }
            }
        }
        sc.close();
    } 
}
    

