package a01;

import java.util.Scanner;

public class U03_3_A01 {
    
    static void eco(int veces){
        for (int contador = veces; contador > 0; --contador){
            System.out.println("ECO");
        }
    }    
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime cuantas veces quieres que se haga el eco: ");
        int a = sc.nextInt();
        eco(a);
    }
}