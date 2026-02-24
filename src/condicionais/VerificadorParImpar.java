package condicionais;

import java.util.Scanner;
import java.util.Locale;

public class VerificadorParImpar {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner Sc = new Scanner(System.in);
        int N;
        System.out.println("Digite Um Numero");
        N = Sc.nextInt();
        if (N % 2 == 0) {
            System.out.println("Este Numero é Pa ");
        } else {
            System.out.println("Este Numero é Impa ");
            Sc.close();
        }
    }
}