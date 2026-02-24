package condicionais;

import java.util.Locale;
import java.util.Scanner;

public class MenuLanchoneteInterativo {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double soma=0.0,preco=0.0;
        String resposta;
        int codigo,quantidade;
        System.out.println("---------- Sitema Da Lanchonete ----------");
        System.out.println("Codigo      Especificação          Preço   ");
        System.out.println("1           Cachorro Quente        R$ 4.00");
        System.out.println("2           X-Salada               R$ 4.50");
        System.out.println("3           X-Bacon                R$ 5.00");
        System.out.println("4           Torrada Simples        R$ 2.00");
        System.out.println("5           Refrigerante           R$ 1.50 ");
        System.out.println("-----------------------------------------");
        System.out.printf("%n Deseja Realiza Algum Pedido Sim/Não? Se Nao Aperte Sair ");
        resposta = sc.next();
        while (resposta.equalsIgnoreCase("Sim")){
            System.out.printf("%n Digite o Codigo Referente Ao Seu Pedido  ou digite sair: ");
            codigo = sc.nextInt();
            switch (codigo){
                case 1 :
                    preco = 4.00;
                    break;
                case 2:
                    preco=4.50;
                    break;
                case 3:
                    preco=5.00;
                    break;
                case 4:
                    preco=2.0;
                    break;
                case 5:
                    preco=1.50;
                    break;
            }
            if(codigo >= 1 && codigo <= 5) {
                System.out.println("Digite a Quantidade");
                quantidade = sc.nextInt();
                soma += preco * quantidade;
                System.out.println("Deseja Adiconar Algo ? Ou Sair?");
            }
            else if (resposta.equalsIgnoreCase("nao")) {
                System.out.println("Voce Digitou Codigo Invalido");
            }
            resposta = sc.next();
        }
        if (soma >0){
            System.out.printf("Valor Total A Pagar: R$%.2f%n",soma);
        }
        System.out.println("Volte Sempre");
        sc.close();
    }
}