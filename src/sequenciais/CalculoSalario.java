package sequenciais;

import java.util.Locale;
import java.util.Scanner;

public class CalculoSalario {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner Sc = new Scanner(System.in);
        int Numb;
        double S,H;
        System.out.println("Digite Seu Numero De Fucionario");
        Numb = Sc.nextInt();
        System.out.println("Digite Sua Quantidade De Horas Trabalhada");
        H = Sc.nextDouble();
        System.out.println("Digite Valor Da Hora Trabalhada");
        S = Sc.nextDouble();
        double Salary = H*S;
        System.out.printf("Seu Salario e De : %.2f%n Seu Numero De Funcionario é : %d " , Salary, Numb);



        Sc.close();
    }
}
