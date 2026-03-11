package a10;

import java.util.Scanner;

public class U03_3_A10 {
    static int fibonacci(int n) {
        int res = 0;
        if (n <= 1) {
            res = 1;
        } else {
            res = fibonacci(n - 1) + fibonacci(n - 2);
        }
        return res;                                  //la secuencia de fibonacci es la suma de los dos numeros finales de una cadena, asiq el
                                                     //primero seria fibonacci(n - 1) y el segundo el otro, y como se van a calcular todo el rato
                                                     //hasta que n sea 1.
    }

    public static void main(String[] args){
        System.out.println("Dame un numero: ");
        Scanner sc = new Scanner(System.in);
        int valor = sc.nextInt();
        System.out.println(fibonacci(valor));
    }
}