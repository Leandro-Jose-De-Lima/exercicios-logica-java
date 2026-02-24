package condicionais;

import java.util.Locale;
import java.util.Scanner;

public class CalculoPedidoLanche {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int codigo,quantidade;
        System.out.println("---------- Sitema Da Lanchonete ----------");
        System.out.println("Codigo      Especificação          Preço   ");
        System.out.println("1           Cachorro Quente        R$ 4.00");
        System.out.println("2           X-Salada               R$ 4.50");
        System.out.println("3           X-Bacon                R$ 5.00");
        System.out.println("4           Torrada Simples        R$ 2.00");
        System.out.println("5           Refrigerante           R$ 1.50 ");
        System.out.println("-----------------------------------------");
        System.out.printf("%n Digite o Codigo Referente Ao Seu Pedido ");
        codigo = sc.nextInt();
        System.out.println("Digite a Quantidade");
        quantidade = sc.nextInt();
        if (codigo == 1){
            System.out.printf("Valor Total é R$:%.2f ",4.00*quantidade );
        }
        else if (codigo == 2){
            System.out.printf("Valor Total é R$:%.2f ",4.50 *quantidade );
        }
        else if(codigo == 3){
            System.out.printf("Valor Total é R$:%.2f ",5.00*quantidade );
        }
        else if(codigo ==4){
            System.out.printf("Valor Total é R$:%.2f ",2.00*quantidade );
        }
        else if(codigo == 5){
            System.out.printf("Valor Total é R$:%.2f ",1.50*quantidade );
        }
        else{
            System.out.println("Codigo Nao Se refere Ao Disponivel No Cardapio");
        }
        sc.close();
    }
}
