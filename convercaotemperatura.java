import java.util.Scanner;

public class convercaotemperatura {
   public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);

    System.out.print("Digite a temperatura em graus Celsius");
    double c =entrada.nextDouble();
    double f = (c*9/5)+32;
    double k = c+273.15;
    System.out.println("Temperatura em Celsius"+c);
    System.out.println("Temperatura em Fahrenheit"+f);
    System.out.println("Temperatura em Kelvin"+k);

      entrada.close();
   }
}
