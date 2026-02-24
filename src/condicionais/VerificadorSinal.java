package condicionais;

import java.util.Scanner;
import java.util.Locale;

public class VerificadorSinal {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner Sc =new Scanner(System.in);
        int N;
        System.out.println("Digite Um Numero");
        N = Sc.nextInt();
        if (N < 0){
            System.out.println("Este Numero é Negativo");
        }
        else {
            System.out.println("Este Numero é Positivo");
        }

        Sc.close();
    }
}
