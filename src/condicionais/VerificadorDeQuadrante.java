package condicionais;

import java.util.Scanner;
import java.util.Locale;

public class VerificadorDeQuadrante {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc =new Scanner(System.in);
        double x,y;
        System.out.println("Digite Uma Cordenada");
        x = sc.nextDouble();
        System.out.println("Digite outra Cordenada");
        y = sc.nextDouble();
        if (x == 0.0 && y == 0.0){
            System.out.println("Origem");
        }
        else if(x> 0.0 && y >0.0){
            System.out.println("Q1");

        }
        else if(x< 0.0 && y > 0.0 ){
            System.out.println("Q2");

        }
        else if(x< 0.0 && y < 0.0){
            System.out.println("Q3");

        }
        else if(x> 0.0 && y<0.0){
            System.out.println("Q4");

        }
    }
}
