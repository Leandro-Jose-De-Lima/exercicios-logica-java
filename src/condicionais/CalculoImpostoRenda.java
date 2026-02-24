package condicionais;

import java.util.Locale;
import java.util.Scanner;

public class CalculoImpostoRenda {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double salary,imposto;
        System.out.println("Digite Seu Salario");
        salary = sc.nextDouble();
        if (salary >= 0 && salary <= 2000.0){
            System.out.println("Insento");
        }
        else if(salary >2000.01 && salary <3000.00){
            imposto = (salary-2000.00) * 0.08;
            System.out.printf("R$: %.2f%n", imposto);
        }
        else if(salary >3000.01 && salary < 4500){
            imposto = (salary-2000.00) * 0.18;
            System.out.printf("R$: %.2f%n", imposto);
 
        }
        else {
            imposto = (salary-2000.00) * 0.28;
            System.out.printf("R$: %.2f%n", imposto);
        }
        sc.close();
    }
}
