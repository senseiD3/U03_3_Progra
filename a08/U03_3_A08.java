package a08;

import java.util.Scanner;

public class U03_3_A08 {
    static int mayor (int a, int b){
        int resultado = a > b ? a : b;
        return (resultado);
    }
    
    static int mayor (int a, int b, int c){
        int resultado = a > b ? (a > c ? a : c) : (b > c ? b : c);
        return (resultado);
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame dos o tres numeros, si solo quieres dos asignale 0 al tercero: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();
        
        if (num3 == 0 && num1 != num2){
            System.out.println ("El mayor es: " + mayor(num1, num2));
        } else{
            System.out.println("Son iguales");
        }
        
        if (num1 != num2 || num1 != num3 || num2 != num3){
            System.out.println("El mayor es: " + mayor(num1, num2, num3));
        } else{
            System.out.println("Son iguales");
        }
    }
}