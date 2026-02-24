package sequenciais;

import java.util.Locale;

public class FormatacaoDeSaida {public static void main(String[] args) {
    String Product1 = "Computer";
    String Product2 = "Office Desk";
    int age =30;
    int code =5290;
    char Gender= 'f';
    double Price1 = 2100.0;
    double Price2 = 650.50;
    double Measure = 53.234567;

    System.out.printf("Products: %n %s, Which Price Is $ %.2f%n %s, Which Price Is $ %.2f%n%n Record: %d Years Old, Code %d And Gender: %s%n%n Measue With Eight Decimal Places: %.8f%n Rouded (Three Decimal Places: %.3f%n ",Product1 ,Price1 , Product2, Price2, age, code, Gender, Measure, Measure  );
    Locale.setDefault(Locale.US);
    System.out.printf("Us Decimal Point: %.3f" , Measure);



    }
}

