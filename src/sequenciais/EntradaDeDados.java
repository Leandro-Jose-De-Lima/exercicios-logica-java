import javax.lang.model.element.Name;
import java.util.Scanner;

public class EntradaDeDados {
    public static void main(String[] args){
        System.out.println("Ola Bem Vindo a Clinica Saude Por Favor Digite  Seu Primeiro  Nome:  ");
        Scanner Entrada = new Scanner(System.in);
        int idade;
        String Name;
        Name= Entrada.next();
        System.out.println("Agora Digite Sua  Idade? :");
        idade = Entrada.nextInt();
        System.out.printf("Prazer %s Voçê Tem %d Anos De Idade%n" ,Name, idade);

        }
    }