package a09_v2;
//versión iterativa
import java.util.Scanner;

public class U03_3_A09_V2 {
    static int operacion(int a, int n){
        int resultado = 1;
        
        do{
            --n;
            resultado *= a;
        } while (n > 0);
        
        return resultado;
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
