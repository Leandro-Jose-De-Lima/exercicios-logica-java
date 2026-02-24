import java.util.Locale;

import static java.util.Locale.US;
import static java.util.Locale.setDefault;

public class  Main{

    public static void main(String[] args) {
        int  y =32;
        double x = 10.35784;
        String name ="Leandro";
        int age = 27;
        double salary = 3800.0;
        System.out.println("Hello Word");
        System.out.println("Olá  Mundo");
        System.out.println(y);
        System.out.println(x);
        System.out.printf("%.2f%n" , x);
        System.out.printf("%.4f%n" , x);
        Locale.setDefault(Locale.US);
        System.out.printf("%.4f%n" , x);
        System.out.println("Resultado = " + x + " Metros");
        //isso acima e concatenação
        System.out.printf("Resultado = %.2f Metros%n" ,  x);
        /*isso e concatenacao de varios elementos em uma linha
        %f= ponto flutuante %n quebra de linha %d numero interiro %stexto
         */
        System.out.printf("%s Tem %d Anos e Ganha R$ %.2f Reais%n ", name,age,salary);

    }
}