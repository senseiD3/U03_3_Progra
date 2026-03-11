package a09;
//versión recursiva
import java.util.Scanner;

public class U03_3_A09 {
    static int operacion(int a, int n){
        --n;
        
        if (n > 0){
            a *= operacion(a, n);
        }
        return a;
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un numero: ");
        int num = sc.nextInt();
        int potencia = -1;
        
        do {
            System.out.println("A cuanto quieres elevarlo: ");
            potencia = sc.nextInt();
        } while (potencia < 0);
        
        System.out.println(operacion(num, potencia));
    }   
}
