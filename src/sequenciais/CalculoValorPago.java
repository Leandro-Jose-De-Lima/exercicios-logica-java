package sequenciais;

import java.util.Locale;
import java.util.Scanner;

public class CalculoValorPago {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner Sc = new Scanner(System.in);
        int Cod ,Cod2, Qua,Qua2;
        double Val, Val2 , Som;
        System.out.println("Digite Codigo Do Produto");
        Cod = Sc.nextInt();
        System.out.println("Digite a Quantidade");
        Qua = Sc.nextInt();
        System.out.println("Digite o Valor da Unidade");
        Val = Sc.nextDouble();
        System.out.println("Digite o Codigo Do Outro Produto");
        Cod2 = Sc.nextInt();
        System.out.println("Digite a Quantidade");
        Qua2 = Sc.nextInt();
        System.out.println("Digite o Valor da Unidade");
        Val2 = Sc.nextDouble();
        Som = Qua * Val + Qua2 * Val2;
        System.out.printf("Valor A Pagar: R$  %.2f%n", Som );

        Sc.close();
    }
}
