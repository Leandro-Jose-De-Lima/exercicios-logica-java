package condicionais;

import java.util.Locale;
import java.util.Scanner;

public class VerificadorDeIntervalo {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc =new Scanner(System.in);
        double entrada;
        System.out.println("Digite um Numero");
        entrada = sc.nextDouble();
        if (0<= entrada  && entrada <= 25 ){
            System.out.println("intervalo [0,25]");
        }
        else if (entrada >25 && entrada <= 50){
            System.out.println("intervalo [25,50]");
        }
        else if (entrada >50 && entrada <= 75) {
            System.out.println("intervalo [50,75]");
        }
        else if (entrada >75 && entrada <= 100) {
            System.out.println("intervalo entre [75,100]");
        }
        else {
            System.out.println("Numero Fora do intervalo");
            }
        sc.close();
    }
}
