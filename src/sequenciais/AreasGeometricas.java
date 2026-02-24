package sequenciais;

import java.util.Locale;
import java.util.Scanner;

public class AreasGeometricas {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner Sc = new Scanner(System.in);
        double A,B,C;
        double Pi = 3.14159;
        double R1, R2,R3,R4,R5;
        System.out.println("Digite Um Numero");
        A = Sc.nextDouble();
        System.out.println("Digite Outro Numero");
        B = Sc.nextDouble();
        System.out.println("Digite o Ultimo Numero");
        C = Sc.nextDouble();
        R1 = A  * C / 2;
        System.out.printf("Triangulo e : %.3f%n " ,R1);
        R2 = Pi * C * C;
        System.out.printf("Circulo : %.3f%n " ,R2);
        R3 = (A+B) *C /2;
        System.out.printf("Trapezio : %.3f%n", R3 );
        R4 = B *B ;
        System.out.printf("Quadrado : %.3f%n", R4 );
        R5 = A*B;
        System.out.printf("Retangulo: %.3f%n", R5);
        Sc.close();

    }
}