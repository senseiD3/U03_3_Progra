package ejem;

import java.util.Scanner;

public class Ejemplo {
    static int suma (int a, int b){
        int resultado = a + b;
        return resultado;
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame dos numeros: ");
        int primero = sc.nextInt();
        int segundo = sc.nextInt();
        
        System.out.println(suma(primero, segundo));
        
    }
}
