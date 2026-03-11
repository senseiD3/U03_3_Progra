package a06;

import java.util.Scanner;

public class U03_3_A06 {
    static int muestraPares (int n){
        if (n % 2 == 0){
            return n;
        } else{
            return 1;
        }
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame una cifra: ");
        int a = sc.nextInt();
        
        for (int i = 1; i != a; ++i){
            if (muestraPares(i) != 1){
                System.out.println(i);
            }
        }
    }
}
