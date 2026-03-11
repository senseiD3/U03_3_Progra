package a04;

import java.util.Scanner;

public class U03_3_A04 {
    
    static int mayor (int a, int b){
        int resultado = a > b ? a : b;
        return (resultado);
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame dos numeros: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        
        if (num1 != num2){
            System.out.println("El mayor es: " + mayor(num1, num2));
        } else{
            System.out.println("Son iguales");
        }
    }
}