package a03;

import java.util.Scanner;

public class U03_3_A03 {
    
    static void area (double r, double a){
        double resultado = ((2*Math.PI) * r) * (a+r);
        System.out.println(resultado);
    }
    
    static void volumen (double r, double a){
        double resultado = (Math.PI * (r*r)) * a;
        System.out.println(resultado);
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el radio: ");
        double radio = sc.nextDouble();
        System.out.println("Dime la altura: ");
        double altura = sc.nextDouble();
        System.out.println("Quieres calcular el area (1), o el volumen (2): ");
        int opcion = sc.nextInt();
        
        switch (opcion){
            case 1 -> area(radio, altura);
            case 2 -> volumen(radio, altura);
            default -> System.out.println("Opcion no valida");
        }
    }
}
