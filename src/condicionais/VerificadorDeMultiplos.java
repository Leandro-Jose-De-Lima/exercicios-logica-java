package condicionais;

import java.util.Locale;
import java.util.Scanner;

public class VerificadorDeMultiplos {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int n1,n2;
        System.out.println("Digite Um Numero: ");
        n1 = sc.nextInt();
        System.out.println("Digite outro Numero:");
        n2 = sc.nextInt();
        if (n1 % n2 == 0){
            System.out.println("Estes numeros  sao Mutiplos!");
        }
        else {
            System.out.println("Este Numeros Nao Sao Mutiplos");
        }
        sc.close();
    }
}
