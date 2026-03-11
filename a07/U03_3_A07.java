package a07;

import java.util.Scanner;

public class U03_3_A07 {
    static int segundos(int d, int h, int m){
        d = ((d * 24) * 60) * 60;
        h = (h * 60) * 60;
        m = m * 60;
        return (d + h + m);
    }
    
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dias: ");
        int dias = sc.nextInt();
        System.out.println("Horas: ");
        int horas = sc.nextInt();
        System.out.println("Minutos: ");
        int minutos = sc.nextInt();
        
        System.out.println("En total son: " + segundos(dias, horas, minutos) + " segundos");
    }
}
