package sequenciais;

import java.util.Scanner;
import java.util.Locale;

public class SomaDeNumeros {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner Sc = new Scanner(System.in);
        System.out.println("------------ Somadora De Numeros ---------------");
        System.out.println();
        int Numero1, Numero2;
        System.out.println("Digite Um Numero Inteiro Para Realizar a Soma: ");
        Numero1 = Sc.nextInt();
        System.out.println("Digite Mais Um Numero :");
        Numero2 = Sc.nextInt();
        int Soma = Numero1 + Numero2;
        System.out.println("Resultado Da Sua Soma é:" + Soma);
        System.out.println("--------------- Obrigado Por Utilizar Nosso Sistema -----------------------");
        Sc.close();

    }
}
