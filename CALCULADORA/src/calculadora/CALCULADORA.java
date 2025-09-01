/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadora;

import java.util.Scanner;

/**
 *
 * @author Duoc
 */
public class CALCULADORA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Se crea el objeto
        Scanner sc = new Scanner(System.in);
        
        //Solicita Datos
       
        System.out.println("1.- Suma");
        System.out.println("2.- Resta");
        System.out.println("3.- Division");
        System.out.println("4.- Multiplicacion");
        System.out.println("5.-Calcular cuadrado");
        
        System.out.println("Ingrese la operacion que desea realizar: ");
        
        String opcion = sc.nextLine();
        
        System.out.print("");
     
        
        // No es necesario volver a poner el tipo de dato a una 
                //variable ya declarada   
        
        
        switch (opcion) {
            case "1":
                System.out.println("Ingrese el primer valor");
                Integer a = sc.nextInt();
                System.out.println("Ingrese el segundo valor");
                Integer b = sc.nextInt();
                Integer resultado = a + b;
                
                System.out.println("El resultado es: "+ resultado);
                      
                break;
            case "2":
                System.out.println("Ingrese el primer valor");
                a = sc.nextInt();
                System.out.println("Ingrese el segundo valor");
                b = sc.nextInt();
                resultado = a - b;
                
                System.out.println("El resultado es: "+ resultado);
                
                break;
            case "3":
                System.out.println("Ingrese el primer valor");
                a = sc.nextInt();
                System.out.println("Ingrese el segundo valor");
                b = sc.nextInt();
                resultado = a + b;
                
                System.out.println("El resultado es: "+ resultado);
                break;
            case "4":
                System.out.println("Ingrese el primer valor");
                a = sc.nextInt();
                System.out.println("Ingrese el segundo valor");
                b = sc.nextInt();
                resultado = a + b;
                
                System.out.println("El resultado es: "+ resultado);
                break;
            case "5":
                System.out.println("Ingrese el primer valor");
                a = sc.nextInt();
                System.out.println("Ingrese el segundo valor");
                b = sc.nextInt();
                
                Integer c1 = a * a;
                Integer c2 = b * b;
                System.out.println("El cuadrado del primer numero es: "+ c1 + " y el cuadrado del segundo numero es:" + c2);
                break;
                
            case "6":
                System.out.println("Ingrese el primer valor");
                a = sc.nextInt();
                System.out.println("Ingrese el segundo valor");
                b = sc.nextInt();
                
                c1 = a * a * a;
                c2 = b * b * b;
                System.out.println("El cubo del primer numero es: "+ c1 + " y el cubo del segundo numero es:" + c2);
                
                break;
            default:
                throw new AssertionError();
        }
            
        }
        
    }
    

