package condicionais;

import java.util.Locale;
import java.util.Scanner;

public class CalculadoraDuracaoJogo {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int h1 ,h2 ,d;
        System.out.println("Digite a Hora Inicial Do Jogo");
        h1 = sc.nextInt();
        System.out.println("Digite a Hora Final Do Jogo");
        h2 = sc.nextInt();
        if (h1 < h2){
            d = h2 -h1;
        }
        else{
            d = (24 - h1) + h2;
        }
        System.out.printf(" O Jogo Teve: %02d:00 Horas De Duração ", d);
        sc.close();
    }
}