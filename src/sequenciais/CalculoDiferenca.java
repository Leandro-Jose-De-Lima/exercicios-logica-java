package sequenciais;

import java.util.Scanner;

public class CalculoDiferenca {
    public static void main(String[] args){
        int A, B , C , D, Di;
        Scanner Sc = new Scanner(System.in);
        System.out.println("CALCULO DE DIFERENCA");
        System.out.println();
        System.out.println("Digite Um Numero: ");
        A = Sc.nextInt();
        System.out.println("Digite Outro numero");
        B = Sc.nextInt();
        System.out.println("Mais Um");
        C = Sc.nextInt();
        System.out.println("Digite O Ultimo Numero");
        D = Sc.nextInt();
        Di = A*B - C *D;


        System.out.println("A Diferencia é :" + Di );


    }
}
