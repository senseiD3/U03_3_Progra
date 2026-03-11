package a02;

import java.util.Scanner;

public class U03_3_A02 {
    
    static void parametros (int primero, int segundo){
        if (primero == segundo){
            System.out.println("Son iguales");
        } else {
            if (primero > segundo){
                --primero;
                while (primero > segundo){
                    System.out.println(primero);
                    --primero;
                }
            } else {
                --segundo;
                while (segundo > primero){
                    System.out.println(segundo);
                    --segundo;
                }
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame dos parametros");
        int a = sc.nextInt();
        int b = sc.nextInt();
        parametros (a, b);
    }
}