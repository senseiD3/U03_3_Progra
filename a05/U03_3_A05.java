package a05;

public class U03_3_A05 {
    
    public static boolean esVocal(char vocal){
        return vocal == 'a' || vocal == 'e' || vocal == 'i' || vocal == 'o' || vocal == 'u';
    }
    
    public static void main(String[] args){
        char letra1 = 'c';
        char letra2 = 'd';
        
        System.out.println(letra1 + "" + esVocal(letra1));
        System.out.println(letra2 + "" + esVocal(letra2));
    }
}
